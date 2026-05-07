package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class gradeTest {
    @Test
    public void check(){
        grade a=new grade();
        assertEquals('F',a.deterninegrade(59));

    }
    @Test
    public void neg(){
        grade a=new grade();
        assertThrows(IllegalArgumentException.class,()->{
            a.deterninegrade(-1);
        });


    }



}