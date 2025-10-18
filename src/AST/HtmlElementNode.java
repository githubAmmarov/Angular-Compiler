package AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlElementNode extends HtmlNode {
    public String tagName;
    public List<HtmlAttributeNode> attributes = new ArrayList<>();
    public List<HtmlNode> children = new ArrayList<>();



    public void addChild(HtmlNode child) {
        children.add(child);
    }

    public List<HtmlNode> getChildren() {
        return children;
    }

    public void addAttribute(HtmlAttributeNode attr) {
        attributes.add(attr);
    }

    public List<HtmlAttributeNode> getAttributes() {
        return attributes;
    }


    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public String getTagName() {
        return tagName;
    }



@Override
public String toString() {
    StringBuilder builder = new StringBuilder("<" + tagName);

    for (HtmlAttributeNode attr : attributes) {
        builder.append(" ").append(attr.toString());
    }

    builder.append(">");

    if (children != null) {
        for (HtmlNode child : children) {
            builder.append(child.toString());
        }
    }

    builder.append("</").append(tagName).append(">");
    return builder.toString();
}
}