package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class cal1Test {
    @Test
    public  void check(){
        cal1 c=new cal1();
        assertEquals(4,c.add(2,2));
    }

}