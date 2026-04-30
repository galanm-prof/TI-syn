// File: Anasint.g4
// TIParser.g4
parser grammar Anasint;

options { tokenVocab=Analex; } // Use tokens from TILexer.g4

// Start rule
program
    : PROGRAM
      TYPES COLON type_declaration_list SEMI
      INDIVIDUALS COLON individual_declaration_list SEMI
      INSTRUCTIONS COLON statement+
      EOF
    ;

// Declaration rules
type_declaration_list: TYPE_ID (COMMA TYPE_ID)*;
individual_declaration_list: ID (COMMA ID)*;

// Statement rules
statement
    : (assignment | addition) SEMI
    ;

assignment
    : (TYPE_ID | ID) EQ type_expression
    ;

addition
    : type_expression BELONGS TYPE_ID
    ;

// Expression rules for types
type_expression
    : NEGATION LPAREN type_expression RPAREN            # negationExpr
    | INTERSECTION LPAREN type_expression COMMA type_expression RPAREN # intersectionExpr
    | UNION LPAREN type_expression COMMA type_expression RPAREN      # unionExpr
    | LBRACE (id_list)? RBRACE                         # enumerationExpr
    | TYPE_ID                                          # namedTypeExpr
    | ID                                               # variableExpr
    ;

id_list
    : ID (COMMA ID)*
    ;