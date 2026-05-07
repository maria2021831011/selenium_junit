package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {
//Write a JUnit test using grouped assertions (assertAll) for the Address class.

    @Test
    void groupassertions(){

        Address ad=new Address("maria","dhaka");
        assertAll("test",()-> assertEquals("maria",ad.getName()),
                ()->assertEquals("dhaka",ad.getDivision()),
                ()->assertEquals("Bangladesh",ad.getCountry())





        );

    }
}