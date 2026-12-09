package com.github.gnodet.test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpressionEvaluatorTest {

    private final ExpressionEvaluator evaluator = new ExpressionEvaluator();

    @Test
    void evaluatesSingleNumber() {
        assertEquals(42.0, evaluator.evaluate("42"));
    }

    @Test
    void evaluatesSimpleAddition() {
        assertEquals(5.0, evaluator.evaluate("2 + 3"));
    }

    @Test
    void evaluatesSimpleSubtraction() {
        assertEquals(1.0, evaluator.evaluate("3 - 2"));
    }

    @Test
    void evaluatesSimpleMultiplication() {
        assertEquals(12.0, evaluator.evaluate("3 * 4"));
    }

    @Test
    void evaluatesSimpleDivision() {
        assertEquals(2.5, evaluator.evaluate("5 / 2"));
    }

    @Test
    void respectsMultiplicationPrecedenceOverAddition() {
        assertEquals(14.0, evaluator.evaluate("2 + 3 * 4"));
    }

    @Test
    void respectsMultiplicationPrecedenceOverSubtraction() {
        assertEquals(7.0, evaluator.evaluate("10 - 3 * 1"));
    }

    @Test
    void respectsDivisionPrecedenceOverAddition() {
        assertEquals(5.0, evaluator.evaluate("2 + 6 / 2"));
    }

    @Test
    void evaluatesLeftToRightForSamePrecedence() {
        assertEquals(3.0, evaluator.evaluate("5 - 3 + 1"));
    }

    @Test
    void evaluatesParentheses() {
        assertEquals(20.0, evaluator.evaluate("(2 + 3) * 4"));
    }

    @Test
    void evaluatesNestedParentheses() {
        assertEquals(18.0, evaluator.evaluate("(2 + (3 + 4)) * 2"));
    }

    @Test
    void evaluatesComplexExpression() {
        assertEquals(10.0, evaluator.evaluate("(2 + 3) * (4 - 2)"));
    }

    @Test
    void evaluatesExpressionWithDecimalNumbers() {
        assertEquals(3.5, evaluator.evaluate("1.5 + 2"));
    }

    @Test
    void evaluatesMultipleOperators() {
        assertEquals(13.0, evaluator.evaluate("1 + 2 * 3 + 4 + 2 * 1"));
    }

    @Test
    void throwsOnDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> evaluator.evaluate("1 / 0"));
    }

    @Test
    void throwsOnNullExpression() {
        assertThrows(IllegalArgumentException.class, () -> evaluator.evaluate(null));
    }

    @Test
    void throwsOnEmptyExpression() {
        assertThrows(IllegalArgumentException.class, () -> evaluator.evaluate(""));
    }

    @Test
    void throwsOnMismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> evaluator.evaluate("(2 + 3"));
    }

    @Test
    void throwsOnExtraClosingParenthesis() {
        assertThrows(IllegalArgumentException.class, () -> evaluator.evaluate("2 + 3)"));
    }

    @Test
    void handlesExpressionWithNoSpaces() {
        assertEquals(14.0, evaluator.evaluate("2+3*4"));
    }

    @Test
    void handlesExpressionWithExtraSpaces() {
        assertEquals(5.0, evaluator.evaluate("  2  +  3  "));
    }
}
