package AST;

import java.util.ArrayList;
import java.util.List;

public class ArrayInlineNode {
    public String name;
    public List<ObjectNode> elements = new ArrayList<>();

    public ArrayInlineNode(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("⟶ Inline Array:\n");
        sb.append("   Name: ").append(name).append("\n");
        sb.append("   Elements:\n");
        for (ObjectNode obj : elements) {
            sb.append("   ").append(obj.toString());
        }
        return sb.toString();
    }
}
