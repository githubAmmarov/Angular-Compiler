package AST;


public class HtmlAttributeNode {
    public enum AttributeKind {
        BASIC,
        BINDING,
        EVENT,
        NG_IF,
        NG_FOR,
        FUNCTION
    }

    public AttributeKind kind;
    public String name;
    public String value;

    // ✅ أضف هذا constructor الافتراضي
    public HtmlAttributeNode() {
        this.kind = AttributeKind.BASIC;
        this.name = "";
        this.value = "";
    }

    // هذا موجود لديك مسبقًا
    public HtmlAttributeNode(AttributeKind kind, String name, String value) {
        this.kind = kind;
        this.name = name;
        this.value = value;
    }

    @Override
    public String toString() {
        return "[" + kind + "] " + name + " = \"" + value + "\"";
    }
}
