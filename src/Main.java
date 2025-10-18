//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import AST.*;

import java.io.IOException;

import AST.ProgramNode;
//import generator.CodeGenerator;
import generator.CodeGenerator;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public Main() {
    }
   // CharStream cs = CharStreams.fromFileName("C:/Users/Ali/IdeaProjects/2222222/src/codeTest.txt");

    public static void main(String[] args) {
        String source = "src/codeTest.txt";
        CharStream cs = null;

        try {
            cs = CharStreams.fromFileName(source);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        TSLexer lexer = new TSLexer(cs);
        CommonTokenStream token = new CommonTokenStream(lexer);
        TSParser parser = new TSParser(token);
        ParseTree tree = parser.program();



        BaseVisitors visitor = new BaseVisitors();
        ProgramNode doc = (ProgramNode) visitor.visit(tree);  // هنا استخدم visitor الجديد


//        System.out.println(doc);

//        if (visitor.symbolTable.hasErrors()) {
//            visitor.symbolTable.printErrors();
//            visitor.symbolTable.printPropertyErrors();
//
//
//        } else{
//            System.out.println("✅ No symbol errors found.");
//        }

        // 5. توليد الكود HTML الكامل في ملف واحد
        CodeGenerator generator = new CodeGenerator();
        generator.generateProgramToSingleHTML(doc);
        System.out.println(generator.generateProgramToSingleHTML(doc));

    }
}
