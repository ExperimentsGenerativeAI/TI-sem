parser grammar Anasint;
options{
   tokenVocab=Analex;
}
program: PROGRAM types individuals instructions EOF;

types: TYPES COLON type_list SEMICOLON;

type_list: TYPE (COMMA type_list)?;

individuals: INDIVIDUALS COLON individual_list SEMICOLON;

individual_list: IDENT (COMMA individual_list)?;

instructions: INSTRUCTIONS COLON instr_list;

instr_list: (instruction)*;

type: named_type | anonymous_type ;

named_type: TYPE;

anonymous_type: OPENBRACKET (individual_list)? CLOSEDBRACKET
   | IDENT
   | NEGATION OPENPAR type CLOSEDPAR
   | (UNION | INTERSECTION) OPENPAR type COMMA type CLOSEDPAR
   ;

instruction: var_assignment
    | type_assignment
    | type_membership
    ;

var_assignment: IDENT ASSIGN IDENT SEMICOLON
   | IDENT ASSIGN type SEMICOLON;

type_assignment : named_type ASSIGN type SEMICOLON;
type_membership : type BELONGS named_type SEMICOLON;
