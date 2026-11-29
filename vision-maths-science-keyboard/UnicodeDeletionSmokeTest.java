import com.saurabhsvision.keyboard.UnicodeDeletion;
public final class UnicodeDeletionSmokeTest {
    private static void eq(int expected,int actual,String caseName){
        if(actual!=expected)throw new AssertionError(caseName+": "+actual+" expected "+expected);
    }
    public static void main(String[] args){
        eq(1,UnicodeDeletion.backspaceUnits(null),"null editor");
        eq(1,UnicodeDeletion.backspaceUnits(""),"empty editor");
        eq(1,UnicodeDeletion.backspaceUnits("a"),"ASCII");
        eq(1,UnicodeDeletion.backspaceUnits("न"),"Devanagari");
        eq(1,UnicodeDeletion.backspaceUnits("aह"),"mixed BMP");
        eq(2,UnicodeDeletion.backspaceUnits("😀"),"emoji surrogate pair");
        eq(2,UnicodeDeletion.backspaceUnits("hi😀"),"emoji after Latin");
        eq(2,UnicodeDeletion.backspaceUnits("a🤖"),"robot emoji after Latin");
        eq(1,UnicodeDeletion.backspaceUnits("😀a"),"Latin after emoji");
        eq(1,UnicodeDeletion.backspaceUnits("a\ud83d"),"orphan high surrogate");
        eq(1,UnicodeDeletion.backspaceUnits("\ude00"),"orphan low surrogate");
        eq(4,UnicodeDeletion.backspaceUnits("🇮🇳"),"flag pair");
        eq(4,UnicodeDeletion.backspaceUnits("🇯🇵"),"another flag pair");
        eq(4,UnicodeDeletion.backspaceUnits("🇮🇳🇯🇵"),"delete only last flag");
        eq("👍🏽".length(),UnicodeDeletion.backspaceUnits("👍🏽"),"emoji skin tone");
        eq("👨‍👩‍👧‍👦".length(),UnicodeDeletion.backspaceUnits("hi👨‍👩‍👧‍👦"),"ZWJ family");
        eq("👩‍💻".length(),UnicodeDeletion.backspaceUnits("👩‍💻"),"woman technologist");
        eq("❤️‍🔥".length(),UnicodeDeletion.backspaceUnits("❤️‍🔥"),"heart on fire");
        eq("*️⃣".length(),UnicodeDeletion.backspaceUnits("*️⃣"),"keycap");
        eq(2,UnicodeDeletion.backspaceUnits("e\u0301"),"decomposed accent");
        eq("कि".length(),UnicodeDeletion.backspaceUnits("कि"),"Hindi vowel matra");
        eq("क्ष".length(),UnicodeDeletion.backspaceUnits("क्ष"),"Hindi conjunct");
        eq(2,UnicodeDeletion.backspaceUnits("word\r\n"),"CRLF newline");
        eq(1,UnicodeDeletion.backspaceUnits("abc😀x"),"ASCII after emoji");
        System.out.println("PASS: UTF-16 deletion handles 24 emoji, Indic, mark and ASCII cases.");
    }
}
