package com.kbanks.app

fun main(args: Array<String>) {
    println("\nHello, Bowler!")
    val scoresheet = BowlingScoresheet()

    val inputList: MutableList<Any> = mutableListOf()
    for (arg in args){
        try {
            val parsedInt = arg.toInt()
            inputList.add(parsedInt)
        } catch (e: NumberFormatException) {
            inputList.add(arg)
        }
    }

    val output = scoresheet.scoreFrames(inputList.toList())
    println(output)
}