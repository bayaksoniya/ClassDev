package com.example.c39b_soniya

import junit.framework.TestCase.assertEquals
import org.junit.Test

class CalculatorUnitTest {
    @Test
    fun addTest(){
        //GIVEN calculator class
        // WHEN adding two numbers
        // THEN add function should return sum of two numbers
        val calculator= Calculator()
        val result= calculator.add(5,5)
        assertEquals(10,result)
    }
}

