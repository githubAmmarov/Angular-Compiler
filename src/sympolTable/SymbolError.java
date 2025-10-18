package sympolTable;

public class SymbolError {
    private final String message;
    private final int line;
    private final int col;

    public SymbolError(String message, int line, int col) {
        this.message = message;
        this.line = line;
        this.col = col;
    }

    @Override
    public String toString() {
        return "Error at line " + line + ", column " + col + ": " + message;
    }
}
