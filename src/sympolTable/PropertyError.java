package sympolTable;

public class PropertyError {
    public final String message;
    public final int line;
    public final int column;

    public PropertyError(String message, int line, int column) {
        this.message = message;
        this.line = line;
        this.column = column;
    }

    @Override
    public String toString() {
        return "✖ Property Error: " + message + " (line " + line + ", col " + column + ")";
    }
}
