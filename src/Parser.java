public class Parser {

    private String inst;
    private Type type;

    public enum Type { A_INSTRUCTION, C_INSTRUCTION, L_INSTRUCTION, NONE }

    public Parser(String inst) {
        this.inst = inst;

        this.inst = stripLine(inst);

        if (this.inst == null) {
            this.type = Type.NONE;
        } else if (this.inst.isEmpty()) {
            this.type = Type.NONE;
        } else if (this.inst.charAt(0) == '@') {
            this.type = Type.A_INSTRUCTION;
        } else if (this.inst.charAt(0) == '(' && this.inst.charAt(this.inst.length() - 1) == ')') {
            this.type = Type.L_INSTRUCTION;
        } else if (this.inst.charAt(0) == '(' && this.inst.charAt(this.inst.length() - 1) != ')') {
            this.type = Type.NONE;
        } else if (this.inst.indexOf("=") >= 0 || this.inst.indexOf(";") >= 0) {
            this.type = Type.C_INSTRUCTION;
        } else {
            this.type = Type.NONE;
        }
    }

    public String getInstruction() {
        if (this.inst == null) {
            return null;
        }
        return this.inst;
    }

    private String stripLine(String line) {
        line = line.trim();

        int commentIndex = line.indexOf("//");

        if (commentIndex >= 0) {
            line = line.substring(0, commentIndex).trim();
        }

        if (line.isEmpty()) {
            return null;
        } else {
            inst = line.replaceAll("\\s+", "");
            return inst;
        }

    }

    public Type instructionType() { return type; }

    public String dest() {
        int dLimit = inst.indexOf('=');
        return (dLimit > 0) ? inst.substring(0, dLimit) : null; // If = symbol is at index 0, invalid c instruction.
    }

    public String comp() {

        int dLimit = inst.indexOf('=');
        int jLimit = inst.indexOf(';');

        // If neither dest nor jump are present, invalid instruction
        if (dLimit < 0 && jLimit < 0) {
            return null;
        }

        int start = (dLimit > 0) ? dLimit + 1 : 0;
        int end = (jLimit > 0) ? jLimit : inst.length();

        return inst.substring(start, end);

    }

    public String jump() {
        int jLimit = inst.indexOf(';');
        return (jLimit > 0) ? inst.substring(jLimit + 1, inst.length()) : null; // If ; symbol is at index 0, invalid c instruction
    }

    public String symbol() {
        if (type.equals(Type.L_INSTRUCTION)) {
            return inst.substring(1, inst.length() - 1);
        } else if (type.equals(Type.A_INSTRUCTION)) {
            return inst.substring(1);
        }
        return null;
    }

    public boolean isNumericAInstruction() {
        return inst.substring(1, inst.length()).chars().allMatch(Character::isDigit);
    }



}
