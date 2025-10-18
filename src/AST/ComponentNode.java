package AST;

import java.util.*;

public class ComponentNode extends Statement {
    private String selector;
    private Boolean standalone;
  //  private String template;
    private String styleUrl;
    private List<String> styleUrls = new ArrayList<>();
    private List<String> imports = new ArrayList<>();
    private List<HtmlNode> templateNodes = new ArrayList<>();

    public void setTemplateNodes(List<HtmlNode> nodes) {
        this.templateNodes = nodes;
    }

    public List<HtmlNode> getTemplateNodes() {
        return templateNodes;
    }


    public void setSelector(String selector) { this.selector = selector; }
    public void setStandalone(Boolean standalone) { this.standalone = standalone; }
   // public void setTemplate(String template) { this.template = template; }
    public void setStyleUrl(String styleUrl) { this.styleUrl = styleUrl; }
    public void setStyleUrls(List<String> list) { this.styleUrls = list; }
    public void setImports(List<String> list) { this.imports = list; }

    public String getSelector() { return selector; }
    public Boolean isStandalone() { return standalone; }
   // public String getTemplate() { return template; }
    public String getStyleUrl() { return styleUrl; }
    public List<String> getStyleUrls() { return styleUrls; }
    public List<String> getImports() { return imports; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("⟶ Component Declaration:\n");
        sb.append("  Selector: ").append(selector).append("\n");
        sb.append("  Standalone: ").append(standalone).append("\n");

        if (!templateNodes.isEmpty()) {
            sb.append("  Template :\n");
            for (HtmlNode node : templateNodes) {
                sb.append("    ").append(node.toString()).append("\n");
            }
        }

        sb.append("  StyleUrls: ").append(styleUrls).append("\n");
        sb.append("  Imports: ").append(imports).append("\n");
        return sb.toString();
    }


}