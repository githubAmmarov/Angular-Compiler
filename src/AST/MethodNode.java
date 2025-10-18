package AST;



import java.util.ArrayList;
import java.util.List;

public class MethodNode {
    public String name;
    public List<ParameterNode> parameters = new ArrayList<>();
    public List<String> statements = new ArrayList<>(); // أو كائن StatementNode مخصص

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + "(");
        for (int i = 0; i < parameters.size(); i++) {
            sb.append(parameters.get(i));
            if (i < parameters.size() - 1) sb.append(", ");
        }
        sb.append(")");
        if (!statements.isEmpty()) {
            sb.append("\n     Body: ").append(statements);
        }
        return sb.toString();
    }
}
