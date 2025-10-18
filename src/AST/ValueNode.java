package AST;

public class ValueNode {
    public enum ValueType {
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        REFERENCE
    }
    public String rawValue;
    public ValueType type;

    public ValueNode(String rawValue, ValueType type) {
        this.rawValue = rawValue;
        this.type = type;
    }

    @Override
    public String toString() {
        return rawValue + " (" + type + ")";
    }
}
