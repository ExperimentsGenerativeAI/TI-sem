// Lexical analysis of TI
lexer grammar Analex;

BLANK: ' ' ->skip;
TAB: '\t'->skip;
EOL: '\r'?'\n' ->skip;

fragment DIGIT: [0-9];
fragment LETTER_UPPER_CASE:[A-Z];
fragment LETTER_LOWER_CASE:[a-z];

PROGRAM: 'PROGRAM';
TYPES: 'TYPES';
INDIVIDUALS:'INDIVIDUALS';
INSTRUCTIONS: 'INSTRUCTIONS';
BELONGS: 'belongs';
INTERSECTION: 'intersection';
UNION: 'union';
NEGATION: 'negation';

TYPE : LETTER_UPPER_CASE(LETTER_LOWER_CASE|DIGIT)*;
IDENT : LETTER_LOWER_CASE(LETTER_LOWER_CASE|DIGIT)*;
OPENPAR : '(';
CLOSEDPAR : ')';
OPENBRACKET : '{';
CLOSEDBRACKET : '}';
SEMICOLON : ';';
COLON : ':';
COMMA : ',';
ASSIGN : '=';

BLOCK_COMMENT : '/*' .*? '*/' -> skip ;
LINE_COMMENT : '//' .*? EOL -> skip ;