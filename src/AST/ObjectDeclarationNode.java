package AST;

import java.util.LinkedHashMap;
import java.util.Map;

public class ObjectDeclarationNode extends Statement {
    public String name;
    public Map<String, String> fields = new LinkedHashMap<>();

    public ObjectDeclarationNode(String name) {
        this.name = name;
    }

    public void addField(String key, String value) {
        fields.put(key, value);
    }

    @Override
    public String toString() {
        return "const " + name + " = { " + fields + " };";
    }
}
