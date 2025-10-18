package AST;

public class VarDeclNode extends Statement {
    public String name;
    public String type;
    public String keyword;
    public String value;

    public VarDeclNode(String name, String type, String value,String keyword) {
        this.name = name;
        this.type = type;
        this.keyword = keyword;
        this.value = value;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("→ Variable Declaration:\n");
        sb.append("   keyword: ").append(keyword).append("\n");
        sb.append("   Name: ").append(name).append("\n");
        sb.append("   Type: ").append(type != null ? type : "unspecified").append("\n");
        sb.append("   Value: ").append(value != null ? value : "null");
        return sb.toString();
    }


}
