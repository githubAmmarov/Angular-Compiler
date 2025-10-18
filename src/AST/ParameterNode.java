package AST;


public class ParameterNode {
    public String name;
    public String type;

    public ParameterNode(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public String toString() {
        return name + (type != null ? ": " + type : "");
    }
}
