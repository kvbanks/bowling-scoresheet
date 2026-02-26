package com.kbanks.app

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class BowlingScoresheetTest {

    val scoresheet = BowlingScoresheet()

    @Test
    fun addYourOwnTests() {
        val input = listOf(1, 2, 9, 0, 0, 0, "X") // update this
        val result = scoresheet.scoreFrames(input)
        println("\nSee your custom results here:")
        println(result)
    }

    @Test
    fun testNonNullScores() {
        val testCase1 = listOf(1, 2, 3, 4)
        val expectedResult1 = listOf(3, 7)

        val testCase2 = listOf(1, 2, 4, 4, 8, 1, 9, 0, 3, 4, 5, 4, 7, 1, 2, 0, 0, 0, 2, 6)
        val expectedResult2 = listOf(3, 8, 9, 9, 7, 9, 8, 2, 0, 8)

        assertEquals(expectedResult1, scoresheet.scoreFrames(testCase1))
        assertEquals(expectedResult2, scoresheet.scoreFrames(testCase2))
    }

    @Test
    fun testIncompleteScoring() {
        val testCase1 = listOf(1, 2, "X", 4)
        val expectedResult1 = listOf(3, null, null)

        val testCase2 = listOf(3, 4, 3, "/")
        val expectedResult2 = listOf(7, null)

        val testCase3 = listOf("X", "X")
        val expectedResult3 = listOf(null, null)

        assertEquals(expectedResult1, scoresheet.scoreFrames(testCase1))
        assertEquals(expectedResult2, scoresheet.scoreFrames(testCase2))
        assertEquals(expectedResult3, scoresheet.scoreFrames(testCase3))
    }

    @Test
    fun testEmptyInput() {
        val testCase1: List<Any> = listOf()
        val expectedResult1: List<Int> = emptyList()

        assertEquals(expectedResult1, scoresheet.scoreFrames(testCase1))
    }

    @Test
    fun testValidExtraRollsInTenthFrame() {
        // Strike
        val testCase1 = listOf("X", "X", "X", "X", "X", "X", "X", "X", "X", "X", "X", "X")
        val expectedResult1 = listOf(30, 30, 30, 30, 30, 30, 30, 30, 30, 30)

        // Spare
        val testCase2 = listOf("X", "X", "X", "X", "X", "X", "X", "X", "X", 9, "/", 8)
        val expectedResult2 = listOf(30, 30, 30, 30, 30, 30, 30, 29, 20, 18)

        assertEquals(expectedResult1, scoresheet.scoreFrames(testCase1))
        assertEquals(expectedResult2, scoresheet.scoreFrames(testCase2))
    }

    @Test
    fun testInvalidScoresheets() {
        val testCase1 = listOf(1, "X", 4, 2) // strike on second roll of frame
        val testCase2 = listOf(1, 2, "/", 3) // spare on first roll of frame
        val testCase3 = listOf(9, 8, "e", 2, "i") // invalid input symbols
        val testCase4 = listOf(0, 1, "X", "X", "X", 0, 1, "X", 0, 1, 3, 3, 4, 4, 2, 2, 0, 1, 0, 1) // too many frames
        val testCase5 = listOf("X", "X", "X", "X", "X", "X", "X", "X", "X", "X", "X", "X", "X") // too many frames
        val testCase6 = listOf("X", "X", "X", "X", "X", "X", "X", "X", "X", "X", "X", "/") // invalid spare after strike
        val testCase7 = listOf("X", "X", "X", "X", "X", "X", "X", "X", "X", "X", 8, "X") // invalid strike after non-strike in last frame
        val testCase8 = listOf(1, 2, 18, 1, 3, 4) // invalid numeric input
        val testCase9 = listOf(1, 2, -3, 1, 3, 4) // invalid negative numeric input
        val testCase10 = listOf(1, 2, 8, 8, 3, 4) // invalid frame score input

        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase1)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase2)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase3)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase4)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase5)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase6)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase7)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase8)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase9)
        }
        assertFailsWith<IllegalArgumentException> {
            scoresheet.scoreFrames(testCase10)
        }
    }
}