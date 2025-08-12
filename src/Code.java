import java.util.HashMap;
import java.util.Map;

public final class Code {

    private static final Map<String, String> DEST = new HashMap<>();
    private static final Map<String, String> COMP = new HashMap<>();
    private static final Map<String, String> JUMP = new HashMap<>();

    private static String comp;
    private static String dest;
    private static String jump;

    static {
        // A instructions
        COMP.put("0", "0101010");
        COMP.put("1", "0111111");
        COMP.put("-1", "0111010");
        COMP.put("D", "0001100");
        COMP.put("A", "0110000");
        COMP.put("!D", "0001101");
        COMP.put("!A", "0110001");
        COMP.put("-D", "0001111");
        COMP.put("-A", "0110011");
        COMP.put("D+1", "0011111");
        COMP.put("A+1", "0110111");
        COMP.put("D-1", "0001110");
        COMP.put("A-1", "0110010");
        COMP.put("D+A", "0000010");
        COMP.put("D-A", "0010011");
        COMP.put("A-D", "0000111");
        COMP.put("D&A", "0000000");
        COMP.put("D|A", "0010101");

        // M instructions
        COMP.put("M", "1110000");
        COMP.put("!M", "1110001");
        COMP.put("-M", "1110011");
        COMP.put("M+1", "1110111");
        COMP.put("M-1", "1110010");
        COMP.put("D+M", "1000010");
        COMP.put("D-M", "1010011");
        COMP.put("M-D", "1000111");
        COMP.put("D&M", "1000000");
        COMP.put("D|M", "1010101");

        // DEST
        DEST.put(null, "000");
        DEST.put("M", "001");
        DEST.put("D", "010");
        DEST.put("DM", "011");
        DEST.put("MD", "011");
        DEST.put("A", "100");
        DEST.put("AM", "101");
        DEST.put("MA", "101");
        DEST.put("AD", "110");
        DEST.put("DA", "110");
        DEST.put("ADM", "111");
        DEST.put("AMD", "111");
        DEST.put("DAM", "111");
        DEST.put("DMA", "111");
        DEST.put("MAD", "111");
        DEST.put("MDA", "111");

        // JUMP
        JUMP.put(null, "000");
        JUMP.put("JGT", "001");
        JUMP.put("JEQ", "010");
        JUMP.put("JGE", "011");
        JUMP.put("JLT", "100");
        JUMP.put("JNE", "101");
        JUMP.put("JLE", "110");
        JUMP.put("JMP", "111");

    }

    private Code() {}

    public String addrDec2Bin(int n) {

        if (n > 32767) {
            throw new IllegalStateException("Overflow. Address range is 0-32767");
        }

        StringBuilder to16BitBinary = new StringBuilder(16);
        for (int i = 15; i >= 0; i--) {
            int k = n >> i;
            if ((k & 1) > 0) {
                to16BitBinary.append('1');
            } else {
                to16BitBinary.append('0');
            }
        }
        return to16BitBinary.toString();
    }

    public static String create16BitAddress(int a) {
        if (a < 0 || a > 32767) {
            throw new IllegalArgumentException("Address value is out of range");
        }
        String binAddr = Integer.toBinaryString(a);
        String leadingZeros = "";

        // binAddr may not use 15 digits. Adds leading 0's
        for (int i = 0; i < 15 - binAddr.length(); i++) {
            leadingZeros += "0";
        }

        return "0" + leadingZeros + binAddr;
    }

    public static void comp(String c) {
        comp = COMP.get(c);
        if (comp == null) { throw new IllegalArgumentException("Invalid comp instruction"); }
    }

    public static void dest(String d) {
        dest = DEST.get(d);
        if (dest == null) { throw new IllegalArgumentException("Invalid dest instruction"); }
    }

    public static void jump(String j) {
        jump = JUMP.get(j);
        if (jump == null) { throw new IllegalArgumentException("Invalid jump instruction"); }
    }

    public static String createCInstruction() {
        return "111" + comp + dest + jump;
    }

}
