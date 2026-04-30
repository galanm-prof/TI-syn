/**
 * R Language Parser
 */
// RParser.g4
parser grammar Anasint2;

options { tokenVocab = Analex2; }

// START RULE
// The main entry point for the grammar. Defines the overall program structure.
program:
    PROGRAM
    type_declaration SEMI
    individual_declaration SEMI
    instructions_section
    EOF;

// Section for declaring named types.
type_declaration:
    TYPES COLON type_id_list;

// Section for declaring individuals.
individual_declaration:
    INDIVIDUALS COLON id_list;

// Section containing all executable statements.
instructions_section:
    INSTRUCTIONS COLON statement*;

// A comma-separated list of TYPE_IDs.
type_id_list:
    TYPE_ID (COMMA TYPE_ID)*;

// A comma-separated list of IDs (for individuals).
id_list:
    ID (COMMA ID)*;

// A single statement in the instruction block.
statement:
    // Type 1: Variable assignment (e.g., x = ind3; y = Type2;)
    ID ASSIGN expression SEMI

    // Type 2: Add individuals to a named type (e.g., {ind1} belongs Type1;)
    | type_expression BELONGS TYPE_ID SEMI

    // Type 3: Assign individuals to a named type (e.g., Type3 = {ind1};)
    | TYPE_ID ASSIGN type_expression SEMI;

// An expression that can be assigned to a variable (covers individuals and types).
expression:
    ID // e.g., x = ind1
    | type_expression // e.g., x = Type1 or x = {ind2}
    ;

// A recursive rule that captures any construct evaluating to a type.
// This is a central design decision for handling the language's type system.
type_expression:
    TYPE_ID // A named type
    | ID // A variable holding a type
    | L_BRACE element_list? R_BRACE // An anonymous type via enumeration
    | UNION L_PAREN type_expression COMMA type_expression R_PAREN // Union operation
    | INTERSECTION L_PAREN type_expression COMMA type_expression R_PAREN // Intersection operation
    | NEGATION L_PAREN type_expression R_PAREN // Negation operation
    ;

// A list of elements (individuals or variables) inside an enumeration {}.
element_list:
    ID (COMMA ID)*;