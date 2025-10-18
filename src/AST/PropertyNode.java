package AST;

public class PropertyNode {
    public String name;
    public String type;
    public String value;

    public PropertyNode(String name, String type, String value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("⟶ Property:\n");
        sb.append("   Name: ").append(name).append("\n");

        if (type != null) {
            sb.append("   Type: ").append(type).append("\n");
        } else {
            sb.append("   Type: (unspecified)\n");
        }

        if (value != null) {
            sb.append("   Value: ").append(value).append("\n");
        } else {
            sb.append("   Value: (none)\n");
        }

        return sb.toString();
    }
}
