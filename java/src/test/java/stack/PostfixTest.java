package stack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PostfixTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @DisplayName("a single operand is returned unchanged")
    @CsvSource({
        "a, a", // letter
        "7, 7", // digit
    })
    void singleOperand(String infix, String expected) {
        assertEquals(expected, Postfix.toPostfix(infix));
    }

    // one operator

    @ParameterizedTest(name = "{0} -> {1}")
    @DisplayName("a single operator moves after its two operands")
    @CsvSource({
        "a+b, ab+", // add
        "a-b, ab-", // subtract
        "a*b, ab*", // multiply
        "a/b, ab/", // divide
    })
    void singleOperator(String infix, String expected) {
        assertEquals(expected, Postfix.toPostfix(infix));
    }

    // precedence

    @ParameterizedTest(name = "{0} -> {1}")
    @DisplayName("* and / bind tighter than + and -")
    @CsvSource({
        "a+b*c,     abc*+",     // higher precedence on the right
        "a*b+c,     ab*c+",     // higher precedence on the left
        "a-b/c,     abc/-",     // divide before subtract
        "a*b+c*d,   ab*cd*+",   // two high-precedence groups
        "a+b*c-d,   abc*+d-",   // example from main
        "a+b*c*d-e, abc*d*+e-", // chain inside a low-precedence pair
        "1+2*3,     123*+",     // digits
    })
    void precedence(String infix, String expected) {
        assertEquals(expected, Postfix.toPostfix(infix));
    }

    // ties

    @ParameterizedTest(name = "{0} -> {1}")
    @DisplayName("operators of equal precedence apply left to right")
    @CsvSource({
        "a-b-c, ab-c-", // repeated subtract
        "a/b/c, ab/c/", // repeated divide
        "a-b+c, ab-c+", // mixed + and -
        "a*b/c, ab*c/", // mixed * and /
    })
    void leftAssociative(String infix, String expected) {
        assertEquals(expected, Postfix.toPostfix(infix));
    }

    // duplicates

    @Test
    @DisplayName("repeated operands are all kept")
    void duplicateOperands() {
        assertEquals("aaa*+", Postfix.toPostfix("a+a*a"));
    }
}
