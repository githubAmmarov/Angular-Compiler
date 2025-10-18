package AST;

import java.util.ArrayList;
import java.util.List;

public class ImportStatement extends Statement {
    public List<LibraryItem> libraries = new ArrayList<>();
    public String fromPath;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("⟶ Import Statement:\n");
        sb.append("   Libraries: ");
        for (LibraryItem lib : libraries) {
            sb.append(lib.toString()).append(" ");
        }
        sb.append("\n");
        sb.append("   From: ").append("\"").append(fromPath).append("\"\n");
        return sb.toString();
    }

}
