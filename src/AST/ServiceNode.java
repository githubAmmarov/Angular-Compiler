package AST;

import java.util.List;
import java.util.ArrayList;

public class ServiceNode extends Statement {
    public String name;
    public boolean isInjectable = false;
    public List<MethodNode> methods = new ArrayList<>();

    public ServiceNode(String name) {
        this.name = name;
    }

    public void addMethod(MethodNode method) {
        methods.add(method);
    }

    @Override
    public String toString() {
        return "@Injectable()\nexport class " + name + "Service {\n" + methods + "\n}";
    }
}
