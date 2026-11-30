package io.github.kverify.ruleset

import de.infix.testBalloon.framework.core.testSuite
import io.github.kverify.core.pathName
import kotlin.test.assertEquals
import kotlin.test.assertIs

val ComparableRulesTest by testSuite {
    testSuite("atLeast") {
        test("reports a value below the minimum") {
            val violation = violationFor(4) { atLeast(5) }

            val atLeastViolation = assertIs<AtLeastViolation<*>>(violation)
            assertEquals(5, atLeastViolation.min)
        }

        test("does not report the minimum itself") {
            val violations = violationsFor(5) { atLeast(5) }

            assertNoViolations(violations)
        }

        test("does not report a value above the minimum") {
            val violations = violationsFor(6) { atLeast(5) }

            assertNoViolations(violations)
        }

        test("reports a string below the minimum") {
            val violation = violationFor("a") { atLeast("b") }

            assertIs<AtLeastViolation<*>>(violation)
        }

        test("does not report a string equal to the minimum") {
            val violations = violationsFor("b") { atLeast("b") }

            assertNoViolations(violations)
        }

        test("reports a Double exactly when value < min") {
            for ((value, min) in pairsOf(sampleDoubles)) {
                val violations = violationsFor(value) { atLeast(min) }

                assertEquals(
                    expected = value < min,
                    actual = violations.isNotEmpty(),
                    message = "$value atLeast $min",
                )
            }
        }

        test("reports a Float exactly when value < min") {
            for ((value, min) in pairsOf(sampleFloats)) {
                val violations = violationsFor(value) { atLeast(min) }

                assertEquals(
                    expected = value < min,
                    actual = violations.isNotEmpty(),
                    message = "$value atLeast $min",
                )
            }
        }

        test("does not report positive infinity for a finite minimum") {
            val violations = violationsFor(Double.POSITIVE_INFINITY) { atLeast(Double.MAX_VALUE) }

            assertNoViolations(violations)
        }

        test("uses the default reason") {
            val violation = violationFor(4) { atLeast(5) }

            assertEquals("Must be at least 5", violation.reason)
        }

        test("uses the given reason") {
            val violation = violationFor(4) { atLeast(5, "custom") }

            assertEquals("custom", violation.reason)
        }

        test("reports the path of the context") {
            val context = pathName("field")

            val violation = violationFor(4, context) { atLeast(5) }

            val expectedPath = namePath("field")
            assertViolationPath(expectedPath, violation)
        }
    }

    testSuite("atMost") {
        test("reports a value above the maximum") {
            val violation = violationFor(6) { atMost(5) }

            val atMostViolation = assertIs<AtMostViolation<*>>(violation)
            assertEquals(5, atMostViolation.max)
        }

        test("does not report the maximum itself") {
            val violations = violationsFor(5) { atMost(5) }

            assertNoViolations(violations)
        }

        test("does not report a value below the maximum") {
            val violations = violationsFor(4) { atMost(5) }

            assertNoViolations(violations)
        }

        test("reports a string above the maximum") {
            val violation = violationFor("b") { atMost("a") }

            assertIs<AtMostViolation<*>>(violation)
        }

        test("does not report a string equal to the maximum") {
            val violations = violationsFor("a") { atMost("a") }

            assertNoViolations(violations)
        }

        test("reports a Double exactly when value > max") {
            for ((value, max) in pairsOf(sampleDoubles)) {
                val violations = violationsFor(value) { atMost(max) }

                assertEquals(
                    expected = value > max,
                    actual = violations.isNotEmpty(),
                    message = "$value atMost $max",
                )
            }
        }

        test("reports a Float exactly when value > max") {
            for ((value, max) in pairsOf(sampleFloats)) {
                val violations = violationsFor(value) { atMost(max) }

                assertEquals(
                    expected = value > max,
                    actual = violations.isNotEmpty(),
                    message = "$value atMost $max",
                )
            }
        }

        test("reports positive infinity for a finite maximum") {
            val violation = violationFor(Double.POSITIVE_INFINITY) { atMost(Double.MAX_VALUE) }

            assertIs<AtMostViolation<*>>(violation)
        }

        test("does not report positive infinity for an infinite maximum") {
            val violations = violationsFor(Double.POSITIVE_INFINITY) { atMost(Double.POSITIVE_INFINITY) }

            assertNoViolations(violations)
        }

        test("uses the default reason") {
            val violation = violationFor(6) { atMost(5) }

            assertEquals("Must be at most 5", violation.reason)
        }

        test("uses the given reason") {
            val violation = violationFor(6) { atMost(5, "custom") }

            assertEquals("custom", violation.reason)
        }

        test("reports the path of the context") {
            val context = pathName("field")

            val violation = violationFor(6, context) { atMost(5) }

            val expectedPath = namePath("field")
            assertViolationPath(expectedPath, violation)
        }
    }

    testSuite("greaterThan") {
        test("reports a value below the bound") {
            val violation = violationFor(4) { greaterThan(5) }

            val greaterThanViolation = assertIs<GreaterThanViolation<*>>(violation)
            assertEquals(5, greaterThanViolation.minExclusive)
        }

        test("reports the bound itself") {
            val violation = violationFor(5) { greaterThan(5) }

            assertIs<GreaterThanViolation<*>>(violation)
        }

        test("does not report a value above the bound") {
            val violations = violationsFor(6) { greaterThan(5) }

            assertNoViolations(violations)
        }

        test("reports a string equal to the bound") {
            val violation = violationFor("a") { greaterThan("a") }

            assertIs<GreaterThanViolation<*>>(violation)
        }

        test("does not report a string above the bound") {
            val violations = violationsFor("b") { greaterThan("a") }

            assertNoViolations(violations)
        }

        test("reports a Double exactly when value <= minExclusive") {
            for ((value, minExclusive) in pairsOf(sampleDoubles)) {
                val violations = violationsFor(value) { greaterThan(minExclusive) }

                assertEquals(
                    expected = value <= minExclusive,
                    actual = violations.isNotEmpty(),
                    message = "$value greaterThan $minExclusive",
                )
            }
        }

        test("reports a Float exactly when value <= minExclusive") {
            for ((value, minExclusive) in pairsOf(sampleFloats)) {
                val violations = violationsFor(value) { greaterThan(minExclusive) }

                assertEquals(
                    expected = value <= minExclusive,
                    actual = violations.isNotEmpty(),
                    message = "$value greaterThan $minExclusive",
                )
            }
        }

        test("does not report positive infinity for a finite bound") {
            val violations = violationsFor(Double.POSITIVE_INFINITY) { greaterThan(Double.MAX_VALUE) }

            assertNoViolations(violations)
        }

        test("uses the default reason") {
            val violation = violationFor(5) { greaterThan(5) }

            assertEquals("Must be greater than 5", violation.reason)
        }

        test("uses the given reason") {
            val violation = violationFor(5) { greaterThan(5, "custom") }

            assertEquals("custom", violation.reason)
        }

        test("reports the path of the context") {
            val context = pathName("field")

            val violation = violationFor(5, context) { greaterThan(5) }

            val expectedPath = namePath("field")
            assertViolationPath(expectedPath, violation)
        }
    }

    testSuite("lessThan") {
        test("reports a value above the bound") {
            val violation = violationFor(6) { lessThan(5) }

            val lessThanViolation = assertIs<LessThanViolation<*>>(violation)
            assertEquals(5, lessThanViolation.maxExclusive)
        }

        test("reports the bound itself") {
            val violation = violationFor(5) { lessThan(5) }

            assertIs<LessThanViolation<*>>(violation)
        }

        test("does not report a value below the bound") {
            val violations = violationsFor(4) { lessThan(5) }

            assertNoViolations(violations)
        }

        test("reports a string equal to the bound") {
            val violation = violationFor("a") { lessThan("a") }

            assertIs<LessThanViolation<*>>(violation)
        }

        test("does not report a string below the bound") {
            val violations = violationsFor("a") { lessThan("b") }

            assertNoViolations(violations)
        }

        test("reports a Double exactly when value >= maxExclusive") {
            for ((value, maxExclusive) in pairsOf(sampleDoubles)) {
                val violations = violationsFor(value) { lessThan(maxExclusive) }

                assertEquals(
                    expected = value >= maxExclusive,
                    actual = violations.isNotEmpty(),
                    message = "$value lessThan $maxExclusive",
                )
            }
        }

        test("reports a Float exactly when value >= maxExclusive") {
            for ((value, maxExclusive) in pairsOf(sampleFloats)) {
                val violations = violationsFor(value) { lessThan(maxExclusive) }

                assertEquals(
                    expected = value >= maxExclusive,
                    actual = violations.isNotEmpty(),
                    message = "$value lessThan $maxExclusive",
                )
            }
        }

        test("reports positive infinity for an infinite bound") {
            val violation = violationFor(Double.POSITIVE_INFINITY) { lessThan(Double.POSITIVE_INFINITY) }

            assertIs<LessThanViolation<*>>(violation)
        }

        test("does not report a finite value for an infinite bound") {
            val violations = violationsFor(Double.MAX_VALUE) { lessThan(Double.POSITIVE_INFINITY) }

            assertNoViolations(violations)
        }

        test("uses the default reason") {
            val violation = violationFor(5) { lessThan(5) }

            assertEquals("Must be less than 5", violation.reason)
        }

        test("uses the given reason") {
            val violation = violationFor(5) { lessThan(5, "custom") }

            assertEquals("custom", violation.reason)
        }

        test("reports the path of the context") {
            val context = pathName("field")

            val violation = violationFor(5, context) { lessThan(5) }

            val expectedPath = namePath("field")
            assertViolationPath(expectedPath, violation)
        }
    }

    testSuite("between") {
        test("reports a value below the minimum") {
            val violation = violationFor(1) { between(2, 4) }

            val betweenViolation = assertIs<BetweenViolation<*>>(violation)
            assertEquals(2, betweenViolation.min)
            assertEquals(4, betweenViolation.max)
        }

        test("reports a value above the maximum") {
            val violation = violationFor(5) { between(2, 4) }

            assertIs<BetweenViolation<*>>(violation)
        }

        test("does not report the minimum itself") {
            val violations = violationsFor(2) { between(2, 4) }

            assertNoViolations(violations)
        }

        test("does not report the maximum itself") {
            val violations = violationsFor(4) { between(2, 4) }

            assertNoViolations(violations)
        }

        test("does not report a value inside the range") {
            val violations = violationsFor(3) { between(2, 4) }

            assertNoViolations(violations)
        }

        test("reports a string outside the range") {
            val violation = violationFor("a") { between("b", "d") }

            assertIs<BetweenViolation<*>>(violation)
        }

        test("does not report a string inside the range") {
            val violations = violationsFor("c") { between("b", "d") }

            assertNoViolations(violations)
        }

        test("reports a Double exactly when (value < min) || (value > max)") {
            for ((value, min, max) in triplesOf(sampleDoubles)) {
                val violations = violationsFor(value) { between(min, max) }

                assertEquals(
                    expected = (value < min) || (value > max),
                    actual = violations.isNotEmpty(),
                    message = "$value between $min and $max",
                )
            }
        }

        test("reports a Float exactly when (value < min) || (value > max)") {
            for ((value, min, max) in triplesOf(sampleFloats)) {
                val violations = violationsFor(value) { between(min, max) }

                assertEquals(
                    expected = (value < min) || (value > max),
                    actual = violations.isNotEmpty(),
                    message = "$value between $min and $max",
                )
            }
        }

        test("reports positive infinity for a finite maximum") {
            val violation = violationFor(Double.POSITIVE_INFINITY) { between(0.0, Double.MAX_VALUE) }

            assertIs<BetweenViolation<*>>(violation)
        }

        test("does not report positive infinity for an infinite maximum") {
            val violations = violationsFor(Double.POSITIVE_INFINITY) { between(0.0, Double.POSITIVE_INFINITY) }

            assertNoViolations(violations)
        }

        test("uses the default reason") {
            val violation = violationFor(1) { between(2, 4) }

            assertEquals("Must be between 2 and 4", violation.reason)
        }

        test("uses the given reason") {
            val violation = violationFor(1) { between(2, 4, "custom") }

            assertEquals("custom", violation.reason)
        }

        test("reports the path of the context") {
            val context = pathName("field")

            val violation = violationFor(1, context) { between(2, 4) }

            val expectedPath = namePath("field")
            assertViolationPath(expectedPath, violation)
        }
    }
}

private val sampleDoubles =
    listOf(
        Double.NEGATIVE_INFINITY,
        -Double.MAX_VALUE,
        -100.5,
        -1.0,
        -0.5,
        -Double.MIN_VALUE,
        -0.0,
        0.0,
        Double.MIN_VALUE,
        0.5,
        0.9999999999999999,
        1.0,
        1.0000000000000002,
        100.5,
        Double.MAX_VALUE,
        Double.POSITIVE_INFINITY,
        Double.NaN,
    )

private val sampleFloats =
    listOf(
        Float.NEGATIVE_INFINITY,
        -Float.MAX_VALUE,
        -100.5f,
        -1.0f,
        -0.5f,
        -Float.MIN_VALUE,
        -0.0f,
        0.0f,
        Float.MIN_VALUE,
        0.5f,
        0.99999994f,
        1.0f,
        1.0000001f,
        100.5f,
        Float.MAX_VALUE,
        Float.POSITIVE_INFINITY,
        Float.NaN,
    )

private fun <T> pairsOf(values: List<T>): List<Pair<T, T>> =
    values.flatMap { first ->
        values.map { second -> first to second }
    }

private fun <T> triplesOf(values: List<T>): List<Triple<T, T, T>> =
    pairsOf(values).flatMap { (first, second) ->
        values.map { third -> Triple(first, second, third) }
    }
