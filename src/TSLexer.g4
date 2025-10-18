lexer grammar TSLexer ;

IMPORT         : 'import';
EXPORT         : 'export';
FROM           : 'from';
CLASS          : 'class';
INTERFACE      : 'interface';
ENUM           : 'enum';
CONST          : 'const';
LET            : 'let';
VAR            : 'var';
FUNCTION       : 'function';
CONSTRUCTOR    : 'constructor';
EXTENDS        : 'extends';
IMPLEMENTS     : 'implements';
NEW            : 'new';
RETURN         : 'return';
SUPER          : 'super';
THIS           : 'this';

AT             : '@';

INJECTABLE     : 'Injectable';
PROVIDEDIN     : 'providedIn';
COMPONENT      : 'Component';
SELECTOR       : 'selector';
TEMPLATE       : 'template';
STYLEURL       : 'styleUrl';
STYLEURLS      : 'styleUrls';
IMPORTS        : 'imports';

INPUT          : 'Input';
OUTPUT         : 'Output';
EVENTEMITTER   : 'EventEmitter';
COMMONMODULE   : 'CommonModule';
STANDALONE     : 'standalone';

ANY            : 'any';
BOOLEAN        : 'boolean';
NUMBERTYPE     : 'number';
STRINGTYPE     : 'string';
OBJECT         : 'object';
VOID           : 'void';
AS             : 'as';
ARRAY          : 'Array';
COLOR          : 'color';
TRUE           : 'true';
FALSE          : 'false';
NULL           : 'null';

LBRACE         : '{';
RBRACE         : '}';
LBRACKET       : '[';
RBRACKET       : ']';
LPAREN         : '(';
RPAREN         : ')';
COLON          : ':';
SEMICOLON      : ';';
COMMA          : ',';
DOT            : '.';
EQUALS         : '=';
ARROW          : '=>';
LT             : '<';
GT             : '>';
SLASH          : '/';
BACKTICK       : '`' -> pushMode(HTML_MODE);

NUMBER         : [0-9]+ ('.' [0-9]+)?;
STRING_LITERAL : ('\'' (~['\\\r\n])* '\'') | ('"' (~["\\\r\n])* '"');
IDENTIFIER     : [a-zA-Z_][a-zA-Z0-9_-]*;

WHITESPACE     : [ \t\r\n]+ -> channel(HIDDEN);
LINE_COMMENT   : '//' ~[\r\n]* -> skip;
BLOCK_COMMENT  : '/*' .*? '*/' -> skip;
mode HTML_MODE;

CLOSE_MODE    : '`' -> popMode;
HTML_COMMENT  : '<!--' .*? '-->';
SEA_WS        : (' ' | '\t' | '\r'? '\n')+;

TAG_OPEN      : '<' -> pushMode(TAG);
HTML_TEXT     : ~('<'|'`')+;
DTD           : '<!' .*? '>';
mode TAG;

TAG_CLOSE        : '>' -> popMode;
TAG_SLASH_CLOSE  : '/>' -> popMode;
TAG_SLASH        : '/';
TAG_EQUALS       : '=' -> pushMode(ATTVALUE);

NGFOR            : '*ngFor' -> pushMode(NGSTATEMENT);
NGIF             : '*ngIf' -> pushMode(NGSTATEMENT);

HTMLLBRACKET     : '[';
HTMLRBRACKET     : ']';
TAG_NAME         : TAG_NameStartChar TAG_NameChar*;

Function         : '(' TAG_NAME ')' -> pushMode(NGSTATEMENT);

TAG_WHITESPACE   : [ \t\r\n] -> channel(HIDDEN);

fragment TAG_NameChar:
    TAG_NameStartChar
    | '-' | '_' | '.' | DIGIT
    | '\u00B7' | '\u0300' ..'\u036F' | '\u203F' ..'\u2040';

fragment TAG_NameStartChar:
    [:a-zA-Z]
    | '\u2070' ..'\u218F'
    | '\u2C00' ..'\u2FEF'
    | '\u3001' ..'\uD7FF'
    | '\uF900' ..'\uFDCF'
    | '\uFDF0' ..'\uFFFD';

fragment DIGIT: [0-9];
mode NGSTATEMENT;

EQ           : '=' WHITESPACE* '"';
LET_KW        : 'let';
OF           : 'of';
NOT          : '!';
ELSE         : 'else';
LPAREN_NG    : '(';
RPAREN_NG    : ')';
NUM          : [0-9]+;

IDENTIFIER_NG: [a-zA-Z_][a-zA-Z0-9_-]*;

HTMLOPERATOR : '>' | '<' | '==' | '<=' | '>=' | '!=' | '||' | '&&';
SEMICOLON_NG : ';';


NG_CLOSE     : '"' -> popMode;

NG_WHITESPACE   : [ \t\r\n] -> channel(HIDDEN);
mode ATTVALUE;

ATTVALUE_VALUE : ' '* ATTRIBUTE -> popMode;

ATTRIBUTE :
      DOUBLE_QUOTE_STRING
    | SINGLE_QUOTE_STRING
    | ATTCHARS
    | HEXCHARS
    | DECCHARS;

fragment ATTCHARS         : ATTCHAR+ ' '?;
fragment ATTCHAR          : '-' | '_' | '.' | '/' | '+' | ',' | '?' | '=' | ':' | ';' | '#' | [0-9a-zA-Z];
fragment HEXCHARS         : '#' [0-9a-fA-F]+;
fragment DECCHARS         : [0-9]+ '%'?;

fragment DOUBLE_QUOTE_STRING : '"' ~[<"]* '"';
fragment SINGLE_QUOTE_STRING : '\'' ~[<']* '\'';