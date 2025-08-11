import java.util.HashMap;
import java.util.Map;

public final class SymbolTable {

    private static final Map<String, Integer> table = new HashMap<>();
    private static final int VAR_START = 16;
    private static final int VAR_END = 16383;
    private static int currRow = VAR_START;

    static {
        // Predefined
        table.put("SP", 0);
        table.put("LCL", 1);
        table.put("ARG", 2);
        table.put("THIS", 3);
        table.put("THAT", 4);

        // R addresses
        for (int i = 0; i < 16; i++) {
            table.put("R" + i, i);
        }

        // KBD & SCRN
        table.put("KBD", 24576);
        table.put("SCREEN", 16384);
    }

    private SymbolTable() {

    }

    private static boolean contains(String key) {
        return table.containsKey(key);
    }

    private static Integer get(String key) {
        if (!contains(key)) {
            throw new IllegalStateException("Symbol " + key + " not found");
        }
        return table.get(key);
    }

    private static void putVariable(String key) {
        if (currRow > VAR_END) {
            throw new IllegalStateException("Out of memory");
        }
        table.put(key, currRow);
        currRow++;
    }

    public static void addLabel(String key, int rom) {
        if (contains(key)) {
            throw new IllegalStateException("Symbol already assigned");
        }
        table.put(key, rom);
    }

    public static int lookupVariable(String key) {

        if (!contains(key)) {
            putVariable(key);
        }
        return get(key);
    }





}
