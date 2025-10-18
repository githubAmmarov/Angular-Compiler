parser grammar TSParser;

options { tokenVocab = TSLexer ; }

program
    : statement* ;

statement
    : importStatement                   #ImportStat
    | classDeclaration                  #ClassDecl
    | componentDeclaration              #ComponentDecl
    | functionDeclaration               #FunctionDecl
    | arrowFunction                     #ArrowFun
    | variableDeclaration               #VariableDecl
    | arrayDeclaration                  #ArrayDecl
    | tupleDeclaration                  #TupleDecl
    | enumDeclaration                   #EnumDecl
    | functionCall                      #FunctionCallStatement
    | RETURN expression?                #ReturnStatement
    | interfaceDeclaration              #InterfaceDecl
    | objectDeclaration                 #ObjectDecl
    | serviceDeclaration                #ServiceDecl
    ;

serviceDeclaration
    : AT INJECTABLE LPAREN serviceBody RPAREN ;

serviceBody
    : LBRACE serviceProperty RBRACE ;

serviceProperty
    : PROVIDEDIN COLON STRING_LITERAL ;

variableDeclaration
    : (VAR | LET | CONST) IDENTIFIER COLON type (EQUALS value)? SEMICOLON     #VarTypedDecl
    | (VAR | LET | CONST) IDENTIFIER EQUALS arrowFunction                     #VarArrowFuncDecl
    | (VAR | LET | CONST) IDENTIFIER EQUALS functionDeclaration               #VarFuncDecl ;

arrayDeclaration
    : (VAR | LET | CONST) IDENTIFIER COLON ARRAY LT type GT EQUALS arrayValue SEMICOLON ;

tupleDeclaration
    : (VAR | LET | CONST) IDENTIFIER COLON tupleType EQUALS tupleValue SEMICOLON ;

tupleType
    : LBRACKET type (COMMA type)* RBRACKET ;

tupleValue
    : LBRACKET value (COMMA value)* RBRACKET ;

arrayValue
    : LBRACKET value (COMMA value)* RBRACKET ;

functionDeclaration
    : FUNCTION IDENTIFIER LPAREN parameterList? RPAREN returnType? functionBody ;

arrowFunction
    : parameterListOrSingle ARROW (expression | functionBody) ;

parameterListOrSingle
    : LPAREN parameterList? RPAREN     #ParamList
    | IDENTIFIER                       #SingleParam ;

parameterList
    : parameter (COMMA parameter)* ;

parameter
    : IDENTIFIER COLON type ;

returnType
    : COLON type ;

functionBody
    : LBRACE statement* RBRACE ;

functionCall
    : (IDENTIFIER DOT)* IDENTIFIER LPAREN argumentList? RPAREN SEMICOLON ;

argumentList
    : expression (COMMA expression)* ;

expression
    : IDENTIFIER                        #ExprIdentifier
    | NUMBER                            #ExprNumber
    | STRING_LITERAL                    #ExprString
    | TRUE                              #ExprTrue
    | FALSE                             #ExprFalse
    | NULL                              #ExprNull
    | THIS (DOT IDENTIFIER)*           #ExprThisAccess
    | functionCall                      #ExprFunctionCall
    | array                             #ExprArray ;

interfaceDeclaration
    : (EXPORT)? INTERFACE IDENTIFIER (EXTENDS IDENTIFIER)? LBRACE body=interfaceBody? RBRACE

    ;


interfaceBody
    : (interfaceMemberDeclaration SEMICOLON?)* ;

interfaceMemberDeclaration
    : propertySignature                #PropertyMember
    | methodSignature                  #MethodMember ;

propertySignature
    : IDENTIFIER COLON type ;

methodSignature
    : IDENTIFIER LPAREN (parameter (COMMA parameter)*)? RPAREN COLON type ;

enumDeclaration
    : ENUM IDENTIFIER LBRACE enumBody RBRACE ;

enumBody
    : enumMember (COMMA enumMember)* ;

enumMember
    : IDENTIFIER (EQUALS NUMBER)?      #EnumValue ;

importStatement
    : IMPORT LBRACE library (COMMA library)* RBRACE FROM STRING_LITERAL SEMICOLON ;

library
    : COMPONENT                        #LibComponent
    | INJECTABLE                       #LibInjectable
    | COMMONMODULE                     #LibCommonModule
    | INPUT                            #LibInput
    | OUTPUT                           #LibOutput
    | EVENTEMITTER                     #LibEventEmitter
    | IDENTIFIER                       #LibIdentifier ;
objectDeclaration
    : (LET | VAR | CONST) IDENTIFIER EQUALS NEW IDENTIFIER LPAREN (value (COMMA value)*)? RPAREN ;
classDeclaration
    : (EXPORT)? CLASS IDENTIFIER (EXTENDS IDENTIFIER)? (IMPLEMENTS IDENTIFIER (COMMA IDENTIFIER)*)? LBRACE classBody RBRACE ;

classBody
    : ( arrayInline |propertyDeclaration | methodDeclaration |  constructorDeclaration)* ;

constructorDeclaration
    : CONSTRUCTOR LPAREN parameterList? RPAREN LBRACE methodBody RBRACE ;

propertyDeclaration
    : IDENTIFIER (COLON type)? (EQUALS value)? SEMICOLON ;

methodDeclaration
    : IDENTIFIER LPAREN (parameter (COMMA parameter)*)? RPAREN (COLON type)? LBRACE methodBody RBRACE ;

arrayInline
    : IDENTIFIER EQUALS array SEMICOLON ;

methodBody
    : (
        SUPER LPAREN argumentList? RPAREN SEMICOLON
        | THIS (DOT IDENTIFIER)* EQUALS value SEMICOLON
        | statement
        | arrayInline
    )* ;

componentDeclaration
    : AT COMPONENT LPAREN componentBody RPAREN  ;


componentBody
    : LBRACE componentProperty (COMMA componentProperty)* RBRACE ;

componentProperty
    : SELECTOR COLON STRING_LITERAL           #SelectorProp
    | STANDALONE COLON (TRUE | FALSE)?        #StandaloneProp
    | TEMPLATE COLON templateContent          #TemplateProp
    | STYLEURLS COLON array                   #StyleUrlsProp
    | STYLEURL COLON STRING_LITERAL           #StyleUrlProp
    | IMPORTS COLON array                     #ImportsProp ;

templateContent
    : BACKTICK htmlElement* CLOSE_MODE ;

value
    : STRING_LITERAL                  #ValString
    | IDENTIFIER                      #ValIdentifier
    | NUMBER                          #ValNumber
    | TRUE                            #ValTrue

    | FALSE                           #ValFalse
    | NULL                            #ValNull
    | array                           #ValArray
      | COMMONMODULE         #ValCommonModule;

array
    : LBRACKET arrayElement (COMMA arrayElement)* RBRACKET #ParsedArray
    ;

arrayElement
    : value       #ArryValue
    | object      #ArrayObject
    ;

object
    : LBRACE objectField (COMMA objectField)* RBRACE       #ParsedObject
    ;

objectField
    : IDENTIFIER COLON value                               #ObjField

    ;

type
    : NUMBERTYPE
    | STRINGTYPE
    | ANY
    | OBJECT
    | BOOLEAN
    | VOID
    | IDENTIFIER ;

htmlRules
    : htmlElement* ;

htmlElements
    : htmlMisc* htmlElement htmlMisc* ;

htmlElement
    : TAG_OPEN TAG_NAME htmlAttribute*
      (
        TAG_CLOSE (htmlContent TAG_OPEN TAG_SLASH TAG_NAME TAG_CLOSE)?
        | TAG_SLASH_CLOSE
      ) ;

htmlContent
    : htmlChardata? ((htmlElement | htmlComment) htmlChardata?)* ;

htmlAttribute
    : TAG_NAME (TAG_EQUALS ATTVALUE_VALUE)?                            #BasicAttribute
    | HTMLLBRACKET TAG_NAME HTMLRBRACKET (TAG_EQUALS ATTVALUE_VALUE)?  #BracketAttribute
    | Function EQ IDENTIFIER_NG LPAREN_NG IDENTIFIER_NG* RPAREN_NG NG_CLOSE #FunctionAttribute
    | NGFOR EQ LET_KW IDENTIFIER_NG OF IDENTIFIER_NG NG_CLOSE          #NgForAttribute
    | NGIF EQ (
        (NOT? IDENTIFIER_NG)
        | (IDENTIFIER_NG HTMLOPERATOR IDENTIFIER_NG)
        | (IDENTIFIER_NG HTMLOPERATOR NUM)
      ) NG_CLOSE                                                       #NgIfAttribute ;

htmlChardata
    : HTML_TEXT
    | SEA_WS ;

htmlMisc
    : htmlComment
    | SEA_WS ;

htmlComment
    : HTML_COMMENT ;