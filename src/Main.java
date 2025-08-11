import java.io.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        if (args.length > 0) {
            String filePath = args[0];
            String line;
            int pc;
            ArrayList<String> writeLines = new ArrayList<>();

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


                    // This part fucks up because it determines the type in the constructor before stripping. Fix this by stripping whitespace before determining type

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
                            //binInst = Code.create16BitAddress(address);
                            writeLines.add(Code.create16BitAddress(address));
                        } else {
                            address = Integer.parseInt(parser.symbol());
                            //binInst = Code.create16BitAddress(address);
                            writeLines.add(Code.create16BitAddress(address));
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
                        //binInst = Code.createCInstruction();
                        writeLines.add(Code.createCInstruction());
                    }

                    // Advances counter. L-Instruction above should short circuit the advance.
                    pc++;
                }
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }

            File f = new File(filePath);
            String outFile = f.getName();
            outFile = outFile.substring(0, outFile.indexOf("."));
            outFile = outFile + ".hack";

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(outFile))) {
                for (int i = 0; i < writeLines.size(); i++) {
                    bw.write(writeLines.get(i));
                    if (i < writeLines.size() - 1) { // skip newline after last
                        bw.newLine();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }




        }
    }
}