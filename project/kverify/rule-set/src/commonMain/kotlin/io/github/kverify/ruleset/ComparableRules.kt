@file:kotlin.jvm.JvmMultifileClass
@file:kotlin.jvm.JvmName("RulesKt")

package io.github.kverify.ruleset

import io.github.kverify.core.ValidationPathSegment
import io.github.kverify.core.ValueValidationScope
import io.github.kverify.core.ViolationWithPath
import io.github.kverify.core.failIf
import io.github.kverify.core.toValidationPath

public class AtLeastViolation<T : Comparable<T>>(
    public val min: T,
    override val validationPath: List<ValidationPathSegment>,
    override val reason: String,
) : ViolationWithPath {
    override fun toString(): String = "AtLeastViolation(min=$min, validationPath=$validationPath, reason=$reason)"

    override fun equals(other: Any?): Boolean =
        when {
            this === other -> {
                true
            }

            other !is AtLeastViolation<*> -> {
                false
            }

            else -> {
                min == other.min &&
                    validationPath == other.validationPath &&
                    reason == other.reason
            }
        }

    override fun hashCode(): Int {
        var result = min.hashCode()
        result = 31 * result + validationPath.hashCode()
        result = 31 * result + reason.hashCode()
        return result
    }
}

public class AtMostViolation<T : Comparable<T>>(
    public val max: T,
    override val validationPath: List<ValidationPathSegment>,
    override val reason: String,
) : ViolationWithPath {
    override fun toString(): String = "AtMostViolation(max=$max, validationPath=$validationPath, reason=$reason)"

    override fun equals(other: Any?): Boolean =
        when {
            this === other -> {
                true
            }

            other !is AtMostViolation<*> -> {
                false
            }

            else -> {
                max == other.max &&
                    validationPath == other.validationPath &&
                    reason == other.reason
            }
        }

    override fun hashCode(): Int {
        var result = max.hashCode()
        result = 31 * result + validationPath.hashCode()
        result = 31 * result + reason.hashCode()
        return result
    }
}

public class GreaterThanViolation<T : Comparable<T>>(
    public val minExclusive: T,
    override val validationPath: List<ValidationPathSegment>,
    override val reason: String,
) : ViolationWithPath {
    override fun toString(): String = "GreaterThanViolation(minExclusive=$minExclusive, validationPath=$validationPath, reason=$reason)"

    override fun equals(other: Any?): Boolean =
        when {
            this === other -> {
                true
            }

            other !is GreaterThanViolation<*> -> {
                false
            }

            else -> {
                minExclusive == other.minExclusive &&
                    validationPath == other.validationPath &&
                    reason == other.reason
            }
        }

    override fun hashCode(): Int {
        var result = minExclusive.hashCode()
        result = 31 * result + validationPath.hashCode()
        result = 31 * result + reason.hashCode()
        return result
    }
}

public class LessThanViolation<T : Comparable<T>>(
    public val maxExclusive: T,
    override val validationPath: List<ValidationPathSegment>,
    override val reason: String,
) : ViolationWithPath {
    override fun toString(): String = "LessThanViolation(maxExclusive=$maxExclusive, validationPath=$validationPath, reason=$reason)"

    override fun equals(other: Any?): Boolean =
        when {
            this === other -> {
                true
            }

            other !is LessThanViolation<*> -> {
                false
            }

            else -> {
                maxExclusive == other.maxExclusive &&
                    validationPath == other.validationPath &&
                    reason == other.reason
            }
        }

    override fun hashCode(): Int {
        var result = maxExclusive.hashCode()
        result = 31 * result + validationPath.hashCode()
        result = 31 * result + reason.hashCode()
        return result
    }
}

public class BetweenViolation<T : Comparable<T>>(
    public val min: T,
    public val max: T,
    override val validationPath: List<ValidationPathSegment>,
    override val reason: String,
) : ViolationWithPath {
    override fun toString(): String = "BetweenViolation(min=$min, max=$max, validationPath=$validationPath, reason=$reason)"

    override fun equals(other: Any?): Boolean =
        when {
            this === other -> {
                true
            }

            other !is BetweenViolation<*> -> {
                false
            }

            else -> {
                min == other.min &&
                    max == other.max &&
                    validationPath == other.validationPath &&
                    reason == other.reason
            }
        }

    override fun hashCode(): Int {
        var result = min.hashCode()
        result = 31 * result + max.hashCode()
        result = 31 * result + validationPath.hashCode()
        result = 31 * result + reason.hashCode()
        return result
    }
}

/**
 * Reports an [AtLeastViolation] if the value is not at least [min].
 *
 * @param reason the reason of the reported violation, or `null` to use "Must be at least [min]".
 */
public fun <T : Comparable<T>> ValueValidationScope<T>.atLeast(
    min: T,
    reason: String? = null,
) {
    failIf(value < min) {
        AtLeastViolation(
            min = min,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be at least $min",
        )
    }
}

/**
 * Reports an [AtLeastViolation] if the value is not at least [min].
 *
 * The value is compared with [min] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use "Must be at least [min]".
 */
public fun ValueValidationScope<Double>.atLeast(
    min: Double,
    reason: String? = null,
) {
    failIf(value < min) {
        AtLeastViolation(
            min = min,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be at least $min",
        )
    }
}

/**
 * Reports an [AtLeastViolation] if the value is not at least [min].
 *
 * The value is compared with [min] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use "Must be at least [min]".
 */
public fun ValueValidationScope<Float>.atLeast(
    min: Float,
    reason: String? = null,
) {
    failIf(value < min) {
        AtLeastViolation(
            min = min,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be at least $min",
        )
    }
}

/**
 * Reports an [AtMostViolation] if the value is not at most [max].
 *
 * @param reason the reason of the reported violation, or `null` to use "Must be at most [max]".
 */
public fun <T : Comparable<T>> ValueValidationScope<T>.atMost(
    max: T,
    reason: String? = null,
) {
    failIf(value > max) {
        AtMostViolation(
            max = max,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be at most $max",
        )
    }
}

/**
 * Reports an [AtMostViolation] if the value is not at most [max].
 *
 * The value is compared with [max] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use "Must be at most [max]".
 */
public fun ValueValidationScope<Double>.atMost(
    max: Double,
    reason: String? = null,
) {
    failIf(value > max) {
        AtMostViolation(
            max = max,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be at most $max",
        )
    }
}

/**
 * Reports an [AtMostViolation] if the value is not at most [max].
 *
 * The value is compared with [max] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use "Must be at most [max]".
 */
public fun ValueValidationScope<Float>.atMost(
    max: Float,
    reason: String? = null,
) {
    failIf(value > max) {
        AtMostViolation(
            max = max,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be at most $max",
        )
    }
}

/**
 * Reports a [GreaterThanViolation] if the value is not greater than [minExclusive].
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be greater than [minExclusive]".
 */
public fun <T : Comparable<T>> ValueValidationScope<T>.greaterThan(
    minExclusive: T,
    reason: String? = null,
) {
    failIf(value <= minExclusive) {
        GreaterThanViolation(
            minExclusive = minExclusive,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be greater than $minExclusive",
        )
    }
}

/**
 * Reports a [GreaterThanViolation] if the value is not greater than [minExclusive].
 *
 * The value is compared with [minExclusive] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be greater than [minExclusive]".
 */
public fun ValueValidationScope<Double>.greaterThan(
    minExclusive: Double,
    reason: String? = null,
) {
    failIf(value <= minExclusive) {
        GreaterThanViolation(
            minExclusive = minExclusive,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be greater than $minExclusive",
        )
    }
}

/**
 * Reports a [GreaterThanViolation] if the value is not greater than [minExclusive].
 *
 * The value is compared with [minExclusive] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be greater than [minExclusive]".
 */
public fun ValueValidationScope<Float>.greaterThan(
    minExclusive: Float,
    reason: String? = null,
) {
    failIf(value <= minExclusive) {
        GreaterThanViolation(
            minExclusive = minExclusive,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be greater than $minExclusive",
        )
    }
}

/**
 * Reports a [LessThanViolation] if the value is not less than [maxExclusive].
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be less than [maxExclusive]".
 */
public fun <T : Comparable<T>> ValueValidationScope<T>.lessThan(
    maxExclusive: T,
    reason: String? = null,
) {
    failIf(value >= maxExclusive) {
        LessThanViolation(
            maxExclusive = maxExclusive,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be less than $maxExclusive",
        )
    }
}

/**
 * Reports a [LessThanViolation] if the value is not less than [maxExclusive].
 *
 * The value is compared with [maxExclusive] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be less than [maxExclusive]".
 */
public fun ValueValidationScope<Double>.lessThan(
    maxExclusive: Double,
    reason: String? = null,
) {
    failIf(value >= maxExclusive) {
        LessThanViolation(
            maxExclusive = maxExclusive,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be less than $maxExclusive",
        )
    }
}

/**
 * Reports a [LessThanViolation] if the value is not less than [maxExclusive].
 *
 * The value is compared with [maxExclusive] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be less than [maxExclusive]".
 */
public fun ValueValidationScope<Float>.lessThan(
    maxExclusive: Float,
    reason: String? = null,
) {
    failIf(value >= maxExclusive) {
        LessThanViolation(
            maxExclusive = maxExclusive,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be less than $maxExclusive",
        )
    }
}

/**
 * Reports a [BetweenViolation] if the value is not between [min] and [max], inclusive.
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be between [min] and [max]".
 */
public fun <T : Comparable<T>> ValueValidationScope<T>.between(
    min: T,
    max: T,
    reason: String? = null,
) {
    failIf((value < min) || (value > max)) {
        BetweenViolation(
            min = min,
            max = max,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be between $min and $max",
        )
    }
}

/**
 * Reports a [BetweenViolation] if the value is not between [min] and [max], inclusive.
 *
 * The value is compared with [min] and [max] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be between [min] and [max]".
 */
public fun ValueValidationScope<Double>.between(
    min: Double,
    max: Double,
    reason: String? = null,
) {
    failIf((value < min) || (value > max)) {
        BetweenViolation(
            min = min,
            max = max,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be between $min and $max",
        )
    }
}

/**
 * Reports a [BetweenViolation] if the value is not between [min] and [max], inclusive.
 *
 * The value is compared with [min] and [max] according to IEEE-754.
 *
 * @param reason the reason of the reported violation, or `null` to use
 * "Must be between [min] and [max]".
 */
public fun ValueValidationScope<Float>.between(
    min: Float,
    max: Float,
    reason: String? = null,
) {
    failIf((value < min) || (value > max)) {
        BetweenViolation(
            min = min,
            max = max,
            validationPath = validationContext.toValidationPath(),
            reason = reason ?: "Must be between $min and $max",
        )
    }
}
