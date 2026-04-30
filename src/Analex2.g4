/**
 * R Language Lexer
 */
// RLexer.g4
lexer grammar Analex2;


/*
 * =============================================================================
 * Lexer Rules
 * =============================================================================
 */

// Keywords
PROGRAM: 'PROGRAM';
TYPES: 'TYPES';
INDIVIDUALS: 'INDIVIDUALS';
INSTRUCTIONS: 'INSTRUCTIONS';
BELONGS: 'belongs';
UNION: 'union';
INTERSECTION: 'intersection';
NEGATION: 'negation';

// Identifiers
TYPE_ID: [A-Z] [a-zA-Z0-9]*; // Starts with an uppercase letter
ID:      [a-z] [a-zA-Z0-9]*; // Starts with a lowercase letter

// Punctuation and Operators
ASSIGN:     '=';
SEMI:       ';';
COLON:      ':';
L_BRACE:    '{';
R_BRACE:    '}';
L_PAREN:    '(';
R_PAREN:    ')';
COMMA:      ',';

// Whitespace: ignored by the parser
WS: [ \t\r\n]+ -> skip;
COMMENT        : '//' ~[\r\n]* -> skip;