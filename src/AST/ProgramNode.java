package AST;

import java.util.ArrayList;
import java.util.List;

import java.util.List;
import java.util.ArrayList;

public class ProgramNode {
    public List<Statement> statements = new ArrayList<>();

    public void addStatement(Statement stmt) {
        statements.add(stmt);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Program:\n");
        for (Statement stmt : statements) {
            sb.append("  ").append(stmt.toString()).append("\n");
        }
        return sb.toString();
    }
}
