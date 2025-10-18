package AST;



import java.util.List;
import java.util.ArrayList;

public class InterfaceNode extends Statement {
    public String name;
    public List<PropertyNode> properties = new ArrayList<>();

    public InterfaceNode(String name) {
        this.name = name;
    }

    public void addProperty(PropertyNode prop) {
        properties.add(prop);
    }

    @Override
    public String toString() {
        return "interface " + name + " { " + properties + " }";
    }
}
