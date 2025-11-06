package com.example.mycalculator;

import static org.junit.Assert.*;

public class MathEvalTest {



    @org.junit.Test
    public void evalSubtraction(){
        assertEquals("5.0",MathEval.eval("2--3"));;
    }


    @org.junit.Test
    public void evalDivision(){
        assertEquals("Error",MathEval.eval("1/0"));

    }
    @org.junit.Test
    public void evalSubtractionFail(){
        assertEquals("1",MathEval.eval("1-"));
    }

    @org.junit.Test
    public void evalDivisionFail(){
        assertEquals("0",MathEval.eval(" /1"));
    }




}
