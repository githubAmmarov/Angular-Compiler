package AST;


import java.util.ArrayList;
import java.util.List;

public class ClassNode extends Statement {
    public String name;
    public String superClass; // EXTENDS
    public List<String> interfaces = new ArrayList<>(); // IMPLEMENTS
    public List<PropertyNode> properties = new ArrayList<>();
    public List<ArrayInlineNode> arrayInlines = new ArrayList<>();

    public List<MethodNode> methods = new ArrayList<>();

    public boolean isExported = false;


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("→ Class Declaration:\n");
        if (isExported) {
            sb.append("   Exported: true\n");
        }

        sb.append("   Name: ").append(name).append("\n");
        if (superClass != null) {
            sb.append("   Extends: ").append(superClass).append("\n");
        }
        if (!interfaces.isEmpty()) {
            sb.append("   Implements: ").append(interfaces).append("\n");
        }
        if (!properties.isEmpty()) {
            sb.append("   Properties:\n");
            for (PropertyNode prop : properties) {
                sb.append("   ").append(prop.toString());
            }
        }
        if (!arrayInlines.isEmpty()) {
            sb.append("   Array Inlines:\n");
            for (ArrayInlineNode arr : arrayInlines) {
                sb.append("   ").append(arr.toString());
            }
        }

        if (!methods.isEmpty()) {
            sb.append("   Methods: ").append(methods).append("\n");
        }

        return sb.toString();
    }
}
