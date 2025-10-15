package com.example.surfdailyquiz

import kotlin.concurrent.thread

fun main() {
    var a = 0
    val t1 = thread {
        print(a)
        print(a)
    }
    val t2 = thread {
        a = 1
        a = 2
    }
    t1.join()
    t2.join()

    val asad = 1 doubleInt 2
}

infix fun Int.doubleInt(num: Int) = num * 2
