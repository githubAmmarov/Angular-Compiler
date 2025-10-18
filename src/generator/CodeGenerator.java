    package generator;

    import AST.*;
    import java.io.FileWriter;
    import java.io.IOException;
    import java.util.List;

    public class CodeGenerator {

        private StringBuilder htmlBody = new StringBuilder();
        private StringBuilder cssStyles = new StringBuilder();
        private StringBuilder jsCode = new StringBuilder();
        private StringBuilder innerJsCode = new StringBuilder();

        public String generateProgramToSingleHTML(ProgramNode program) {
            for (Statement stmt : program.statements) {
                if (stmt instanceof ComponentNode) {
                    processComponent((ComponentNode) stmt);
                } else {
                    jsCode.append(generateStatement(stmt));
                }
            }


            StringBuilder finalHtml = new StringBuilder();
            finalHtml.append("<!DOCTYPE html>\n<html>\n<head>\n");
            finalHtml.append("  <title>Compiled Output</title>\n");
            finalHtml.append("  <style>\n").append(cssStyles).append("  </style>\n");
            finalHtml.append("</head>\n<meta charset=\"UTF-8\">\n<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><body>\n\n");
            finalHtml.append(htmlBody).append("\n");
            finalHtml.append("  <script>\n").append(jsCode).append(innerJsCode + "\n  </script>\n");
            finalHtml.append("</body>\n</html>");

            saveToFile("output.html", finalHtml.toString());

            return finalHtml.toString();
        }

        private void processComponent(ComponentNode node) {
//            jsCode.append("document.addEventListener('DOMContentLoaded', () => {\n");
//            jsCode.append("    root.innerHTML = `")
//                    .append(generateHtml(node.getTemplateNodes()).replace("`", ""))
//                    .append("`;\n");
            htmlBody.append(generateHtml(node.getTemplateNodes()).replace("`", ""));
//            jsCode.append("  " +
//                    "});\n");

            // CSS
            if (node.getStyleUrl() != null) {
                cssStyles.append("/* Referenced: ").append(node.getStyleUrl()).append(" */\n");
            }
        }

        private String generateHtml(List<HtmlNode> nodes) {
            StringBuilder sb = new StringBuilder();
            for (HtmlNode node : nodes) {
                sb.append(generateHtml(node)).append(" ");
            }
            return sb.toString();
        }
        private String generateHtml(HtmlNode node) {
            if (node instanceof HtmlTextNode) {
                return ((HtmlTextNode) node).text.replace("{{","${").replace("}}","}");
            } else if (node instanceof HtmlElementNode) {

                    HtmlElementNode el = (HtmlElementNode) node;
                    StringBuilder sb = new StringBuilder();
                    sb.append("<").append(el.tagName).append(" ");
                    for (HtmlAttributeNode attr : el.attributes) {
                        sb.append(generateHtmlAttribute(attr, (HtmlElementNode) node)).append(" ");
                    }
                    sb.append(">");
                    for (HtmlNode child : el.children) {
                        sb.append(generateHtml(child));
                    }
                    sb.append("</").append(el.tagName).append(">");
                    return sb.toString();
            }
            return "";
        }

        private String generateHtmlAttribute(HtmlAttributeNode attr ,HtmlElementNode node) {
switch (attr.kind) {
                case BASIC: return attr.name + "=" + attr.value.replace("\"\"","\"") ;
                case BINDING: return  attr.name + "=" + attr.value ;
                case EVENT: return "(" + attr.name + ")=" + attr.value + "";
                case NG_IF: return "*ngIf=" + attr.value + " style=\"display: none;\"";
                case NG_FOR:
                     innerJsCode.append( attr.value + ".forEach(" + attr.name + "=> {\n" +
                        "                const " + attr.name + "Item = document.createElement('div');\n" +
                        "                " + attr.name + "Item.className = 'product-item';\n" +
                        "                productItem.onclick = () => selectProduct(product);\n" +
                        "                \n" +
                        "                productItem.innerHTML = `\n");
                    for (HtmlNode child : node.children) {
                        innerJsCode.append(generateHtml(child).replace("\"{{","${").replace("}}\"", "}"));
                    }
                    innerJsCode.append("`;\n" +
                        "                \n" +
                        "                productList.appendChild(productItem);\n" +
                        "            });");
                     return  "id=\"" + attr.name + "List\" " ;
                case FUNCTION: return "on" + attr.name + "=\"" + attr.value  + "\"";
            }
            return "";
        }
        private String generateStatement(Statement stmt) {
            if (stmt instanceof ClassNode) return generateClass((ClassNode) stmt);
    //        else if (stmt instanceof InterfaceNode)
    //            return generateInterface((InterfaceNode) stmt)
    //            return "";
            else if (stmt instanceof ServiceNode) return generateService((ServiceNode) stmt);
    //        else if (stmt instanceof ImportStatement)
    //            return
    //                    generateImport((ImportStatement) stmt)
    //        ;
            else if (stmt instanceof ObjectDeclarationNode) return generateObjectDeclaration((ObjectDeclarationNode) stmt);
            else if (stmt instanceof VarDeclNode) return generateVariable((VarDeclNode) stmt);
            else if (stmt instanceof ReturnStatementNode) return "return " + ((ReturnStatementNode) stmt).returnValue + ";";
            return "";
        }

        private String generateClass(ClassNode cls) {
            StringBuilder sb = new StringBuilder();
//            if (cls.isExported) sb.append("export ");
//            sb.append("class ").append(cls.name);
//            if (cls.superClass != null) sb.append(" extends ").append(cls.superClass);
//            if (!cls.interfaces.isEmpty()) sb.append(" implements ").append(String.join(", ", cls.interfaces));
//            sb.append(" {\n");
for (PropertyNode prop : cls.properties) {
                sb.append(" let ").append(prop.name).append(" = ").append(prop.value).append(";\n");
            }
            for (ArrayInlineNode arr : cls.arrayInlines) {
                sb.append(" const  ").append(arr.name).append(" = [");
                for ( ObjectNode ele : arr.elements){
                    sb.append(ele.fields.toString().replace("=",":")).append(",\n");
                }
                sb.append("]; \n");
            }
            for (MethodNode method : cls.methods) {
                sb.append(" function ").append(method.name).append("(");
                if (method.parameters != null) {
                    for (int i = 0; i < method.parameters.size(); i++) {
                        sb.append(method.parameters.get(i).name);
                        if (i < method.parameters.size() - 1) {
                            sb.append(", ");
                        }
                    }
                }
                sb.append("){\n");
                for (String stmt : method.statements) {
                    sb.append("    ").append(stmt.replace("this","").replace(".","")).append("\n");
                }
                sb.append("  }\n");
            }

//            sb.append("}\n");
            return sb.toString();
        }

        private String generateInterface(InterfaceNode iface) {
            StringBuilder sb = new StringBuilder("interface " + iface.name + " {\n");
            for (PropertyNode prop : iface.properties) {
                sb.append("  ").append(prop.name).append(": ").append(prop.type).append(";\n");
            }
            sb.append("}\n");
            return sb.toString();
        }

        private String generateService(ServiceNode service) {
            StringBuilder sb = new StringBuilder();
            sb.append("class ").append(service.name).append("Service {\n");
            for (MethodNode method : service.methods) {
                sb.append("  ").append(method.name).append("() {\n");
                for (String stmt : method.statements) {
                    sb.append("    ").append(stmt).append("\n");
                }
                sb.append("  }\n");
            }
            sb.append("}\n");
            return sb.toString();
        }

        private String generateImport(ImportStatement stmt) {
            StringBuilder sb = new StringBuilder("import { ");
            for (int i = 0; i < stmt.libraries.size(); i++) {
                sb.append(stmt.libraries.get(i).name);
                if (i < stmt.libraries.size() - 1) sb.append(", ");
            }
            sb.append(" } from ").append(stmt.fromPath).append(";");
            return sb.toString();
        }

        private String generateObjectDeclaration(ObjectDeclarationNode obj) {
            StringBuilder sb = new StringBuilder("const ").append(obj.name).append(" = {\n");
            for (var entry : obj.fields.entrySet()) {
                sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append(",\n");
            }
            sb.append("};\n");
            return sb.toString();
        }

        private String generateVariable(VarDeclNode var) {
            return var.keyword + " " + var.name  + (var.value != null ? "= " + var.value : "")+ ";";
        }

        private String capitalize(String text) {
            return text.substring(0, 1).toUpperCase() + text.substring(1);
        }
        private void saveToFile(String filename, String content) {
            try (FileWriter writer = new FileWriter(filename)) {
                writer.write(content);
                System.out.println("✅ Saved " + filename);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }