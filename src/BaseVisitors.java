import AST.*;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import sympolTable.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BaseVisitors extends TSParserBaseVisitor {
    public final SymbolTable symbolTable = new SymbolTable();
    @Override
    public ProgramNode visitProgram(TSParser.ProgramContext ctx) {
        ProgramNode program = new ProgramNode();

        for (TSParser.StatementContext stmtCtx : ctx.statement()) {
            Statement stmt = (Statement) visit(stmtCtx);
            if (stmt != null) {
                program.addStatement(stmt);
            }
        }
        return program;
    }

    @Override
    public Statement visitImportStat(TSParser.ImportStatContext ctx) {
        ImportStatement importStmt = new ImportStatement();

        TSParser.ImportStatementContext stmt = (TSParser.ImportStatementContext) ctx.getChild(0);

        for (TSParser.LibraryContext libCtx : stmt.library()) {
            LibraryItem libItem = (LibraryItem) visit(libCtx);
            importStmt.libraries.add(libItem);
            symbolTable.registerImport(libItem.name);
        }
        importStmt.fromPath = stmt.STRING_LITERAL().getText().replace("\"", "");
        return importStmt;
    }

    @Override
    public LibraryItem visitLibComponent(TSParser.LibComponentContext ctx) {
        return new LibraryItem("Component", LibraryItem.LibraryType.COMPONENT);
    }

    @Override
    public LibraryItem visitLibInjectable(TSParser.LibInjectableContext ctx) {
        return new LibraryItem("Injectable", LibraryItem.LibraryType.INJECTABLE);
    }

    @Override
    public LibraryItem visitLibCommonModule(TSParser.LibCommonModuleContext ctx) {
        return new LibraryItem("CommonModule", LibraryItem.LibraryType.COMMON_MODULE);
    }

    @Override
    public LibraryItem visitLibInput(TSParser.LibInputContext ctx) {
        return new LibraryItem("Input", LibraryItem.LibraryType.INPUT);
    }

    @Override
    public LibraryItem visitLibOutput(TSParser.LibOutputContext ctx) {
        return new LibraryItem("Output", LibraryItem.LibraryType.OUTPUT);
    }

    @Override
    public LibraryItem visitLibEventEmitter(TSParser.LibEventEmitterContext ctx) {
        return new LibraryItem("EventEmitter", LibraryItem.LibraryType.EVENT_EMITTER);
    }

    @Override
    public LibraryItem visitLibIdentifier(TSParser.LibIdentifierContext ctx) {
        return new LibraryItem(ctx.IDENTIFIER().getText(), LibraryItem.LibraryType.IDENTIFIER);
    }

    @Override
    public Statement visitClassDecl(TSParser.ClassDeclContext ctx) {
        TSParser.ClassDeclarationContext decl = (TSParser.ClassDeclarationContext) ctx.getChild(0);
        ClassNode classNode = new ClassNode();

        classNode.name = decl.IDENTIFIER(0).getText();

        if (decl.getToken(TSParser.EXTENDS, 0) != null) {
            classNode.superClass = decl.IDENTIFIER(1).getText();
        }
        if (decl.getToken(TSParser.EXPORT, 0) != null) {
            classNode.isExported = true;
        }

        int start = (decl.getToken(TSParser.EXTENDS, 0) != null) ? 2 : 1;
        if (decl.getToken(TSParser.IMPLEMENTS, 0) != null) {
            for (int i = start; i < decl.IDENTIFIER().size(); i++) {
                classNode.interfaces.add(decl.IDENTIFIER(i).getText());
            }
        }

        TSParser.ClassBodyContext bodyCtx = decl.classBody();
        if (bodyCtx != null) {
            for (ParseTree child : bodyCtx.children) {
                if (child instanceof TSParser.ArrayInlineContext arrayCtx) {
                    String name = arrayCtx.IDENTIFIER().getText();
                    ArrayInlineNode arrayNode = new ArrayInlineNode(name);

                    TSParser.ArrayContext arrCtx = arrayCtx.array();
                    if (arrCtx instanceof TSParser.ParsedArrayContext parsedArray) {
                        for (TSParser.ArrayElementContext el : parsedArray.arrayElement()) {
                            if (el instanceof TSParser.ArrayObjectContext objCtx) {
                                ObjectNode obj = visitParsedObject((TSParser.ParsedObjectContext) objCtx.object());
                                arrayNode.elements.add(obj);
                            }
                        }
                    }

                    classNode.arrayInlines.add(arrayNode);
                }  else if (child instanceof TSParser.PropertyDeclarationContext propCtx) {
                String name = propCtx.IDENTIFIER().getText();

                String type = null;
                if (propCtx.type() != null) {
                    type = propCtx.type().getText();
                }

                String value = null;
                if (propCtx.value() != null) {
                    value = propCtx.value().getText();
                }


                int line = propCtx.start.getLine();
                int col = propCtx.start.getCharPositionInLine();
                symbolTable.declareProperty(name, type, line, col);

                classNode.properties.add(new PropertyNode(name, type, value));
            }

            else if (child instanceof TSParser.MethodDeclarationContext methodCtx) {
                    MethodNode method = new MethodNode();
                    method.name = methodCtx.IDENTIFIER().getText();


                    if (methodCtx.parameter() != null) {
                        for (TSParser.ParameterContext paramCtx : methodCtx.parameter()) {
                            String paramName = paramCtx.IDENTIFIER().getText();
                            String paramType = paramCtx.type() != null ? paramCtx.type().getText() : null;
                            method.parameters.add(new ParameterNode(paramName, paramType));
                        }
                    }

                    if (methodCtx.methodBody() != null && methodCtx.methodBody().children != null) {
                        for (ParseTree statement : methodCtx.methodBody().children) {
                            method.statements.add(statement.getText());
                        }
                    }


                    classNode.methods.add(method);
                }


            }
        }

        return classNode;
    }

    @Override
    public ObjectNode visitParsedObject(TSParser.ParsedObjectContext ctx) {
        ObjectNode obj = new ObjectNode();

        for (TSParser.ObjectFieldContext field : ctx.objectField()) {
            String key = field.getChild(0).getText();

            ValueNode value = extractValue((TSParser.ValueContext) field.getChild(2));

            obj.addField(key, value);
        }

        return obj;
    }

    private ValueNode extractValue(TSParser.ValueContext ctx) {
        if (ctx instanceof TSParser.ValStringContext) {
            return new ValueNode(ctx.getText().replace("\"", ""), ValueNode.ValueType.STRING);
        } else if (ctx instanceof TSParser.ValNumberContext) {
            return new ValueNode(ctx.getText(), ValueNode.ValueType.NUMBER);
        } else if (ctx instanceof TSParser.ValTrueContext || ctx instanceof TSParser.ValFalseContext) {
            return new ValueNode(ctx.getText(), ValueNode.ValueType.BOOLEAN);
        } else if (ctx instanceof TSParser.ValNullContext) {
            return new ValueNode("null", ValueNode.ValueType.NULL);
        } else if (ctx instanceof TSParser.ValIdentifierContext) {
            return new ValueNode(ctx.getText(), ValueNode.ValueType.REFERENCE);
        } else {
            return new ValueNode(ctx.getText(), ValueNode.ValueType.STRING);
        }
    }
    public ComponentNode visitComponentDecl(TSParser.ComponentDeclContext ctx) {
        ComponentNode node = new ComponentNode();

        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        symbolTable.checkComponentImport(true, line, col);

        TSParser.ComponentBodyContext bodyCtx = ctx.componentDeclaration()
                .componentBody();

        for (TSParser.ComponentPropertyContext propCtx : bodyCtx.componentProperty()) {
            if (propCtx instanceof TSParser.SelectorPropContext) {
                TSParser.SelectorPropContext sel = (TSParser.SelectorPropContext) propCtx;
                node.setSelector(stripQuotes(sel.STRING_LITERAL().getText()));

            } else if (propCtx instanceof TSParser.StandalonePropContext) {
                TSParser.StandalonePropContext st = (TSParser.StandalonePropContext) propCtx;
                Boolean value = st.TRUE() != null ? Boolean.TRUE : st.FALSE() != null ? Boolean.FALSE : Boolean.TRUE;
                node.setStandalone(value);

            } else if (propCtx instanceof TSParser.TemplatePropContext tp) {
                List<HtmlNode> htmlNodes = visitTemplateContent(tp.templateContent());
                node.setTemplateNodes(htmlNodes);
            }
            else if (propCtx instanceof TSParser.StyleUrlPropContext) {
                TSParser.StyleUrlPropContext su = (TSParser.StyleUrlPropContext) propCtx;
                node.setStyleUrl(stripQuotes(su.STRING_LITERAL().getText()));

            } else if (propCtx instanceof TSParser.StyleUrlsPropContext) {
                TSParser.StyleUrlsPropContext sus = (TSParser.StyleUrlsPropContext) propCtx;
                node.setStyleUrls(collectArrayStrings(sus.array()));

            } else if (propCtx instanceof TSParser.ImportsPropContext) {
                TSParser.ImportsPropContext imp = (TSParser.ImportsPropContext) propCtx;
                node.setImports(collectArrayStrings(imp.array()));
                symbolTable.errors.add(new SymbolError(
                        "❌ 'CommonModule' is used in @Component.imports but not imported from '@angular/common'.",
                        line,
                        col
                ));
            }
        }
        return node;
    }

    @Override
    public List<HtmlNode> visitTemplateContent(TSParser.TemplateContentContext ctx) {
        List<HtmlNode> nodes = new ArrayList<>();

        for (int i = 0; i < ctx.htmlElement().size(); i++) {
            HtmlNode node = visitHtmlElement(ctx.htmlElement().get(i));
            nodes.add(node);
        }
        return nodes;
    }

    @Override
    public HtmlNode visitHtmlElement(TSParser.HtmlElementContext ctx) {
        HtmlElementNode node = new HtmlElementNode();
        node.tagName = ctx.TAG_NAME(0).getText();

        for (int i = 0; i < ctx.htmlAttribute().size(); i++) {

            if(ctx.htmlAttribute().get(i) instanceof TSParser.BasicAttributeContext tp)
                node.addAttribute((HtmlAttributeNode) visitBasicAttribute((TSParser.BasicAttributeContext)ctx.htmlAttribute(i)));
            else if(ctx.htmlAttribute().get(i) instanceof TSParser.BracketAttributeContext tp)
                node.addAttribute((HtmlAttributeNode) visitBracketAttribute((TSParser.BracketAttributeContext)ctx.htmlAttribute(i)));
            else if(ctx.htmlAttribute().get(i) instanceof TSParser.FunctionAttributeContext tp)
                node.addAttribute((HtmlAttributeNode) visitFunctionAttribute((TSParser.FunctionAttributeContext)ctx.htmlAttribute(i)));
            else if(ctx.htmlAttribute().get(i) instanceof TSParser.NgForAttributeContext tp)
                node.addAttribute((HtmlAttributeNode) visitNgForAttribute((TSParser.NgForAttributeContext)ctx.htmlAttribute(i)));
            else if(ctx.htmlAttribute().get(i) instanceof TSParser.NgIfAttributeContext tp)
                node.addAttribute((HtmlAttributeNode) visitNgIfAttribute((TSParser.NgIfAttributeContext)ctx.htmlAttribute(i)));
        }

        if(ctx.htmlContent()!=null){
            visitHtmlContent(ctx.htmlContent(),node);
        }
//        System.out.println("ATTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTT" +  node.tagName);

        return node;
    }

    @Override
    public Object visitBasicAttribute(TSParser.BasicAttributeContext ctx) {
        HtmlAttributeNode htmlNode = new HtmlAttributeNode(HtmlAttributeNode.AttributeKind.BASIC,ctx.TAG_NAME().toString(),ctx.ATTVALUE_VALUE().toString());
        return htmlNode;
    }

    @Override
    public Object visitBracketAttribute(TSParser.BracketAttributeContext ctx) {
        HtmlAttributeNode htmlNode = new HtmlAttributeNode(HtmlAttributeNode.AttributeKind.BINDING,ctx.TAG_NAME().toString(),ctx.ATTVALUE_VALUE().toString());
        return htmlNode;
    }

    @Override
    public Object visitFunctionAttribute(TSParser.FunctionAttributeContext ctx) {
        HtmlAttributeNode htmlNode =
                new HtmlAttributeNode(HtmlAttributeNode.AttributeKind.FUNCTION,ctx.Function().toString(),
                (ctx.IDENTIFIER_NG(0).toString() + ((ctx.IDENTIFIER_NG(1))!= null ? ctx.IDENTIFIER_NG(1).toString() : "")));
        return htmlNode;
    }

    @Override
    public Object visitNgForAttribute(TSParser.NgForAttributeContext ctx) {
        HtmlAttributeNode htmlNode =
                new HtmlAttributeNode(HtmlAttributeNode.AttributeKind.NG_FOR,ctx.IDENTIFIER_NG(0).toString(),
                        (ctx.IDENTIFIER_NG(1).toString()));
        return htmlNode;
    }

    @Override
    public Object visitNgIfAttribute(TSParser.NgIfAttributeContext ctx) {
        HtmlAttributeNode htmlNode =
                new HtmlAttributeNode(HtmlAttributeNode.AttributeKind.NG_IF,"",
                        ((ctx.NOT()!=null ? ctx.NOT() : "") + ctx.IDENTIFIER_NG(0).toString()));
        return htmlNode;
    }


    public Object visitHtmlContent(TSParser.HtmlContentContext ctx,HtmlElementNode node) {
        if(ctx.htmlChardata()!=null){
            for (int i = 0; i < ctx.htmlChardata().size(); i++) {
                node.addChild((HtmlNode) visitHtmlChardata(ctx.htmlChardata(i)));
            }
        }
        if (ctx.htmlElement() != null) {
            for (int i = 0; i < ctx.htmlElement().size(); i++) {
                node.children.add(visitHtmlElement(ctx.htmlElement(i)));
            }
        }
        return node;
    }

    @Override
    public Object visitHtmlChardata(TSParser.HtmlChardataContext ctx) {
        HtmlTextNode htmlText = new HtmlTextNode();
        htmlText.text = ctx.getText();
        return htmlText;
    }


    private static String stripQuotes(String text) {
        if (text == null || text.length() < 2) return text;
        char first = text.charAt(0);
        char last  = text.charAt(text.length() - 1);
        if ((first == '"' || first == '\'') && first == last) {
            return text.substring(1, text.length() - 1);
        }
        return text;
    }

    private static String stripBackticks(String text) {
        if (text == null || text.length() < 2) return text;
        if (text.charAt(0) == '`' && text.charAt(text.length() - 1) == '`') {
            return text.substring(1, text.length() - 1);
        }
        return text;
    }

    private static List<String> collectArrayStrings(TSParser.ArrayContext arrCtx) {
        List<String> list = new ArrayList<String>();
        if (arrCtx instanceof TSParser.ParsedArrayContext) {
            TSParser.ParsedArrayContext parsed = (TSParser.ParsedArrayContext) arrCtx;
            for (TSParser.ArrayElementContext el : parsed.arrayElement()) {
                if (el instanceof TSParser.ArryValueContext) {
                    TSParser.ArryValueContext val = (TSParser.ArryValueContext) el;
                    list.add(stripQuotes(val.value().getText()));
                }
            }
        }
        return list;
    }

    @Override
    public String visitSelectorProp(TSParser.SelectorPropContext ctx) {
        return ctx.STRING_LITERAL().getText().replace("\"", "");
    }

    @Override
    public Boolean visitStandaloneProp(TSParser.StandalonePropContext ctx) {
        return ctx.TRUE() != null;
    }

    @Override
    public String visitTemplateProp(TSParser.TemplatePropContext ctx) {
        return ctx.templateContent().getText();
    }

    @Override
    public String visitStyleUrlProp(TSParser.StyleUrlPropContext ctx) {
        return ctx.STRING_LITERAL().getText().replace("\"", "");
    }

    @Override
    public List<String> visitStyleUrlsProp(TSParser.StyleUrlsPropContext ctx) {
        List<String> urls = new ArrayList<>();
        if (ctx.array() instanceof TSParser.ParsedArrayContext arr) {
            for (TSParser.ArrayElementContext el : arr.arrayElement()) {
                urls.add(el.getText().replace("\"", "").replace("'", ""));
            }
        }
        return urls;
    }

    @Override
    public List<String> visitImportsProp(TSParser.ImportsPropContext ctx) {
        List<String> libs = new ArrayList<>();
        if (ctx.array() instanceof TSParser.ParsedArrayContext arr) {
            for (TSParser.ArrayElementContext el : arr.arrayElement()) {
                libs.add(el.getText().replace("\"", "").replace("'", ""));
            }
        }
        return libs;
    }


    @Override
    public Statement visitVarTypedDecl(TSParser.VarTypedDeclContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String type = ctx.type().getText();
        String value = null;
        String keyword = ctx.getChild(0).getText();
        if (ctx.value() != null) {
            value = ctx.value().getText();
        }

        int line = ctx.start.getLine();
        int col = ctx.start.getCharPositionInLine();
        symbolTable.declare(name, type, line, col);

        return new VarDeclNode(name, type, value,keyword);
    }




}
