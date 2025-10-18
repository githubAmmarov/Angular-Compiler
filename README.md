Angular-Like Language Compiler


A custom compiler for a simplified Angular-like template language, built from scratch in Java.

🛠 Project Overview
This project implements a complete compiler pipeline for a custom language inspired by Angular templates. It transforms template syntax into executable JavaScript code.

⚙️ Compiler Architecture
Lexer & Parser (antlr/)

ANTLR4 grammar definitions for language syntax

Tokenization and syntactic analysis

Abstract Syntax Tree (ast/)

Custom AST node classes representing language constructs

Hierarchical structure for template elements

Semantic Analysis (visitor/, symbol/)

BaseVisitor implementation for AST traversal

Symbol table for variable and component scope management

Semantic error checking and validation

Code Generation (generator/)

JavaScript code emitter

Translates AST nodes to executable JS output

🚀 Features
Angular-like template syntax parsing

Static type checking and semantic validation

Component scope management

JavaScript code generation

Comprehensive error reporting
