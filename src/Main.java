import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        if (args.length > 0) {
            String filePath = args[0];
            String line;
            int pc;

            // First pass
            try (BufferedReader reader1 = new BufferedReader(new FileReader(filePath))) {
                pc = 0;

                while ((line = reader1.readLine()) != null) {
                    Parser parser1 = new Parser(line);

                    line = parser1.stripLine(line);

                    if (line == null) {
                        continue;
                    } else if (parser1.instructionType().equals(Parser.Type.L_INSTRUCTION)) {
                        SymbolTable.addLabel(parser1.symbol(), pc);
                    } else {
                        pc++;
                    }

                }


            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }

            // Second pass
            try (BufferedReader reader2 = new BufferedReader(new FileReader(filePath))) {
                pc = 0;
                while ((line = reader2.readLine()) != null) {

                    Parser parser = new Parser(line);

                    // Strips comments and whitespace
                    line = parser.stripLine(line);
                    if (line == null) {
                        continue;
                    }

                    // Parse code here
                    String binInst;
                    int address;

                    if (parser.instructionType().equals(Parser.Type.A_INSTRUCTION)) {
                        if (!parser.isNumericAInstruction()) {
                            address = SymbolTable.lookupVariable(parser.symbol());
                            binInst = Code.create16BitAddress(address);
                            String foo = "ok";
                        } else {
                            address = Integer.parseInt(parser.symbol());
                            binInst = Code.create16BitAddress(address);
                            String foo = "ok";
                        }
                    } else if (parser.instructionType().equals(Parser.Type.L_INSTRUCTION)) {
                        continue;
                    } else if (parser.instructionType().equals(Parser.Type.C_INSTRUCTION)) {
                        String comp = parser.comp();
                        String dest = parser.dest();
                        String jump = parser.jump();
                        Code.comp(comp);
                        Code.dest(dest);
                        Code.jump(jump);
                        binInst = Code.createCInstruction();
                        String foo = "ok";
                    }

                    // Advances counter. L-Instruction above should short circuit the advance.
                    pc++;
                }
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }

        }
    }
}