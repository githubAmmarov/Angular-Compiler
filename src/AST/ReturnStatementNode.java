package AST;

public class ReturnStatementNode extends Statement {
    public String returnValue;

    public ReturnStatementNode(String value) {
        this.returnValue = value;
    }

    @Override
    public String toString() {
        return "return " + (returnValue != null ? returnValue : "") + ";";
    }
}
