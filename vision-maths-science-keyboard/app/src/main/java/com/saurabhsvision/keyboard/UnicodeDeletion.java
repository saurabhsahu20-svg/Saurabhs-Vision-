package com.saurabhsvision.keyboard;

/**
 * Finds the UTF-16 size of one user-visible character immediately before the
 * cursor. Android's deleteSurroundingTextInCodePoints(1, 0) deletes only one
 * Unicode code point and can strand emoji modifiers, flags and ZWJ sequences.
 *
 * This deliberately small, offline grapheme approximation handles the common
 * IME cases without depending on Android ICU or allocating temporary strings.
 * Editors remain responsible for their own composing/selection behaviour.
 */
public final class UnicodeDeletion {
    private UnicodeDeletion(){}

    private static boolean regionalIndicator(int cp){
        return cp>=0x1F1E6&&cp<=0x1F1FF;
    }
    private static boolean extend(int cp){
        int type=Character.getType(cp);
        return type==Character.NON_SPACING_MARK ||
            type==Character.COMBINING_SPACING_MARK ||
            type==Character.ENCLOSING_MARK ||
            (cp>=0x1F3FB&&cp<=0x1F3FF) || // emoji skin tones
            (cp>=0xE0020&&cp<=0xE007F);    // emoji tag sequences
    }
    private static boolean virama(int cp){
        // Consonant joiners in common Indic scripts. A halant links the
        // consonant on its left to the following one within the same cluster.
        switch(cp){
            case 0x094D:case 0x09CD:case 0x0A4D:case 0x0ACD:
            case 0x0B4D:case 0x0BCD:case 0x0C4D:case 0x0CCD:
            case 0x0D4D:case 0x0DCA:case 0x0E3A:case 0x0F84:
            case 0x1039:case 0x17D2:case 0x1A60:return true;
            default:return false;
        }
    }
    public static int backspaceUnits(CharSequence beforeCursor){
        if(beforeCursor==null||beforeCursor.length()==0)return 1;
        int end=beforeCursor.length();
        int last=Character.codePointBefore(beforeCursor,end);
        int start=end-Character.charCount(last);

        // Every national flag is a pair of regional indicators; do not leave
        // a solitary indicator behind when the user presses backspace.
        if(regionalIndicator(last)){
            if(start>0){
                int previous=Character.codePointBefore(beforeCursor,start);
                if(regionalIndicator(previous))start-=Character.charCount(previous);
            }
            return end-start;
        }
        if(last=='\n' && start>0 && beforeCursor.charAt(start-1)=='\r')
            return end-start+1;

        int cursor=end;
        boolean needsBase=true;
        while(cursor>0){
            int cp=Character.codePointBefore(beforeCursor,cursor);
            int size=Character.charCount(cp);
            if(extend(cp)){
                cursor-=size;
                if(virama(cp))needsBase=true;
                continue;
            }
            if(cp==0x200D){ // Zero-width joiner connects the adjacent emoji.
                cursor-=size;
                needsBase=true;
                continue;
            }
            if(!needsBase)break;
            cursor-=size;
            needsBase=false;
        }
        return Math.max(1,end-cursor);
    }
}
