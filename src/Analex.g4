// TILexer.g4
lexer grammar Analex;

// Keywords
PROGRAM: 'PROGRAM';
TYPES: 'TYPES';
INDIVIDUALS: 'INDIVIDUALS';
INSTRUCTIONS: 'INSTRUCTIONS';
BELONGS: 'belongs';
UNION: 'union';
INTERSECTION: 'intersection';
NEGATION: 'negation';

// Punctuation
SEMI: ';';
COLON: ':';
COMMA: ',';
EQ: '=';
LPAREN: '(';
RPAREN: ')';
LBRACE: '{';
RBRACE: '}';

// Identifiers
// As per the specification, Types start with an uppercase letter.
TYPE_ID: [A-Z] [a-zA-Z0-9]*;
// Individuals and variables start with a lowercase letter.
ID: [a-z] [a-zA-Z0-9]*;


// Whitespace and Comments
WS : [ \t\r\n]+ -> skip;
COMMENT : '//' .*? '\n' -> skip;