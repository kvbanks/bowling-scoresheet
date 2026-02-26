package com.kbanks.app

class BowlingScoresheet {
    fun scoreFrames(scores: List<Any>): List<Int?> {
        val frameScores: MutableList<Int?> = mutableListOf()

        var firstRollOfFrame = true
        var totalFrameScore = 0
        var frameCount = 1

        for (i in 0..<scores.size) {
            // Bowling only has 10 frames; any more is invalid input
            if (frameCount > 10) {
                throw IllegalArgumentException("Invalid input; more than 10 frames")
            }

            when (val score = scores[i]) {
                // Strike
                "X" -> {
                    // Verify X only happens on first roll of frame, otherwise input is invalid
                    if (!firstRollOfFrame) {
                        throw IllegalArgumentException("Invalid input; strike thrown on second roll of frame")
                    }

                    // Get next two scores
                    try {
                        val nextTwoRolls = arrayOf(scores[i + 1], scores[i + 2])
                        val frameScore = getScoresOfNextFrames(nextTwoRolls) + 10
                        frameScores.add(frameScore)
                    } catch (e: IndexOutOfBoundsException) {
                        // there are not two frames following the strike, cannot calculate score yet
                        frameScores.add(null)
                    }

                    // If final 10th frame, verify there are no more than two more rolls
                    if (frameCount == 10) {
                        validateTenthFrame(scores.size - 1, i + 2)
                        break
                    }

                    frameCount++
                }

                // Spare
                "/" -> {
                    // Verify / only happens on second roll of frame, otherwise input is invalid
                    if (firstRollOfFrame) {
                        throw IllegalArgumentException("Invalid input; spare thrown on first roll of frame")
                    }

                    // Get next score
                    try {
                        val nextRoll = arrayOf(scores[i + 1])
                        val frameScore = getScoresOfNextFrames(nextRoll) + 10
                        frameScores.add(frameScore)
                    } catch (e: IndexOutOfBoundsException) {
                        // there is not a following frame, cannot calculate score yet
                        frameScores.add(null)
                    }

                    firstRollOfFrame = true
                    totalFrameScore = 0

                    // If final 10th frame, verify there are no more than one more roll
                    if (frameCount == 10) {
                        validateTenthFrame(scores.size - 1, i + 1)
                        break
                    }
                    frameCount++
                }

                // Integer input
                is Int -> {
                    // Only valid input is 0-9
                    // Although, as per the instructions:
                    // Possible values include zero through nine, a "/" indicating a spare, and an "X" indicating a strike
                    // therefore this check isn't necessary as per the "possible values"
                    if (score !in 0..9) {
                        throw IllegalArgumentException("Invalid input: $score")
                    }

                    totalFrameScore += score

                    // If the frame score is greater than 10, then the two scores are impossible and the input is invalid
                    if (totalFrameScore >= 10) {
                        throw IllegalArgumentException("Invalid input for frame $frameCount: score of $totalFrameScore should be less than 10")
                    }

                    if (firstRollOfFrame) {
                        firstRollOfFrame = false
                    } else {
                        frameScores.add(totalFrameScore)
                        firstRollOfFrame = true
                        totalFrameScore = 0
                        frameCount++
                    }
                }

                // Catch any invalid input
                // Although, as per the instructions:
                // Possible values include zero through nine, a "/" indicating a spare, and an "X" indicating a strike
                // therefore this shouldn't get used
                else -> throw IllegalArgumentException("Invalid input: $score")
            }
        }

        // Incomplete scoring, awaiting second roll of a frame
        if (!firstRollOfFrame) {
            frameScores.add(null)
        }

        return frameScores.toList()
    }

    /**
     * Calculates the additional score to add onto Strikes or Spares
     */
    private fun getScoresOfNextFrames(scores: Array<Any>): Int {
        validateNextFrames(scores)

        var totalScore: Int = 0
        for (score in scores) {
            when (score) {
                "X" -> {
                    totalScore += 10
                }
                "/" -> {
                    totalScore = 10
                }
                else -> {
                    if (score !is Int) {
                        throw IllegalArgumentException("Invalid input")
                    }
                    totalScore += score
                }
            }
        }
        return totalScore
    }

    /**
     * Validates the following:
     * 1. First roll can't be a spare
     * 2. Second roll can't be a spare if first roll was a strike
     * 3. Second roll can only be a strike if first roll was also a strike
     */
    private fun validateNextFrames(scores: Array<Any>) {
        if (scores[0] == "/") {
            throw IllegalArgumentException("Invalid input")
        }

        if (scores.size == 2) {
            if (scores[1] == "/" && scores[0] == "X") {
                throw IllegalArgumentException("Invalid input")
            }

            if (scores[1] == "X" && scores[0] != "X") {
                throw IllegalArgumentException("Invalid input")
            }
        }
    }

    /**
     * If there are more scores to include after indexing the 10th frame,
     * then the input is invalid and we need to throw an exception.
     */
    private fun validateTenthFrame(scoresSize: Int, indexing: Int) {
        if (scoresSize > indexing) {
            throw IllegalArgumentException("Invalid input; more than 10 frames")
        }
    }
}

