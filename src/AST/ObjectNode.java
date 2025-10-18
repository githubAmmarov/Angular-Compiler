package AST;

import java.util.LinkedHashMap;
import java.util.Map;

public class ObjectNode {
    public Map<String, ValueNode> fields = new LinkedHashMap<>();

    public void addField(String key, ValueNode value) {
        fields.put(key, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("⟶ Object:\n");
        for (Map.Entry<String, ValueNode> entry : fields.entrySet()) {
            sb.append("      ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}
