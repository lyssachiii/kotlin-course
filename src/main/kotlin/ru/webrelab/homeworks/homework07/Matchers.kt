package ru.stimmax.ru.webrelab.homeworks.homework07

import java.lang.AssertionError
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.*
import org.hamcrest.TypeSafeDiagnosingMatcher

enum class Color {
    RED,
    BLUE,
    GREEN,
    YELLOW,
    BLACK,
    WHITE
}

data class Shape(
    val sideLength: Float,
    val sideCount: Int,
    val color: Color
)

class SideLengthInRangeMatcher(
    private val min: Float,
    private val max: Float
) : TypeSafeDiagnosingMatcher<Shape>() {

    override fun describeTo(description: Description) {
        description.appendText("side length between ")
            .appendValue(min).appendText(" and ").appendValue(max)
    }

    override fun matchesSafely(item: Shape, mismatchDescription: Description): Boolean {
        return if (item.sideLength < min || item.sideLength > max) {
            mismatchDescription.appendText("side length was ").appendValue(item.sideLength)
            false
        } else true
    }
}

class CornerCountMatcher : TypeSafeDiagnosingMatcher<Shape>() {

    override fun describeTo(description: Description) {
        description.appendText("has correct corner count: 0 for 1-2 sides, otherwise equals side count")
    }

    override fun matchesSafely(item: Shape, mismatchDescription: Description): Boolean {
        val expectedCorners = when {
            item.sideCount <= 2 -> 0
            else -> item.sideCount
        }
        val actualCorners = when {
            item.sideCount <= 2 -> 0
            else -> item.sideCount
        }
        return if (expectedCorners != actualCorners) {
            mismatchDescription.appendText("corners were ").appendValue(actualCorners)
            false
        } else true
    }
}

class EvenSideCountMatcher : TypeSafeDiagnosingMatcher<Shape>() {

    override fun describeTo(description: Description) {
        description.appendText("side count is even")
    }

    override fun matchesSafely(item: Shape, mismatchDescription: Description): Boolean {
        return if (item.sideCount % 2 != 0) {
            mismatchDescription.appendText("side count was ").appendValue(item.sideCount)
            false
        } else true
    }
}

class ColorMatcher(private val expectedColor: Color) : TypeSafeDiagnosingMatcher<Shape>() {

    override fun describeTo(description: Description) {
        description.appendText("color ").appendValue(expectedColor.name)
    }

    override fun matchesSafely(item: Shape, mismatchDescription: Description): Boolean {
        return if (item.color != expectedColor) {
            mismatchDescription.appendText("color was ").appendValue(item.color.name)
            false
        } else true
    }
}

class NegativeSideLengthMatcher : TypeSafeDiagnosingMatcher<Shape>() {

    override fun describeTo(description: Description) {
        description.appendText("side length is not negative")
    }

    override fun matchesSafely(item: Shape, mismatchDescription: Description): Boolean {
        return if (item.sideLength < 0) {
            mismatchDescription.appendText("side length was ").appendValue(item.sideLength)
            false
        } else true
    }
}

class NegativeSideCountMatcher : TypeSafeDiagnosingMatcher<Shape>() {

    override fun describeTo(description: Description) {
        description.appendText("side count is not negative")
    }

    override fun matchesSafely(item: Shape, mismatchDescription: Description): Boolean {
        return if (item.sideCount < 0) {
            mismatchDescription.appendText("side count was ").appendValue(item.sideCount)
            false
        } else true
    }
}


fun main() {

    val shapes = listOf(
        Shape(10f, 3, Color.RED), Shape(5f, 4, Color.BLUE), Shape(7f, 2, Color.GREEN),
        Shape(0.5f, 1, Color.YELLOW), Shape(-3f, 5, Color.BLACK), Shape(8f, -2, Color.WHITE),
        Shape(12f, 6, Color.RED), Shape(15f, 8, Color.BLUE), Shape(20f, 4, Color.GREEN),
        Shape(9f, 5, Color.YELLOW), Shape(2f, 3, Color.BLACK), Shape(11f, 7, Color.WHITE),
        Shape(6f, 10, Color.RED), Shape(3f, 2, Color.BLUE), Shape(4f, 1, Color.GREEN),
        Shape(25f, 12, Color.YELLOW), Shape(30f, 14, Color.BLACK), Shape(35f, 16, Color.WHITE),
        Shape(40f, 18, Color.RED), Shape(50f, 20, Color.BLUE)
    )

    val validShapes = shapes.filter {
        allOf(NegativeSideLengthMatcher(), NegativeSideCountMatcher()).matches(it)
    }
    println("Валидные фигуры (без отрицательных значений): ${validShapes.size}")

    val redShapes = shapes.filter { ColorMatcher(Color.RED).matches(it) }
    println("Красные фигуры: ${redShapes.size}")

    val evenSides = shapes.filter { EvenSideCountMatcher().matches(it) }
    println("Четные стороны: ${evenSides.size}")

    val rangeShapes = shapes.filter { SideLengthInRangeMatcher(5f, 20f).matches(it) }
    println("Длина 5-20: ${rangeShapes.size}")

    println()

    try {
        assertThat(shapes[4], NegativeSideLengthMatcher())
    } catch (e: AssertionError) {
        println("Негативная длина: ${e.message}")
    }

    try {
        assertThat(shapes[5], NegativeSideCountMatcher())
    } catch (e: AssertionError) {
        println("Негативное количество сторон: ${e.message}")
    }

    println()

    val redValid = shapes.filter {
        allOf(NegativeSideLengthMatcher(), NegativeSideCountMatcher(), ColorMatcher(Color.RED)).matches(it)
    }
    println("Красные и валидные: ${redValid.size}")

    val redOrBlue = shapes.filter {
        allOf(
            NegativeSideLengthMatcher(),
            NegativeSideCountMatcher(),
            anyOf(ColorMatcher(Color.RED), ColorMatcher(Color.BLUE))
        ).matches(it)
    }
    println("Красные/синие и валидные: ${redOrBlue.size}")
}
