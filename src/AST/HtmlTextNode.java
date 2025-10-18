package AST;

public class HtmlTextNode extends HtmlNode {
    public String text;
    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
    @Override
    public String toString() {
        return text;
    }
}
