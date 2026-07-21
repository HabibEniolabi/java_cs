package com.variables;

//They're 2 categories of types in Java
// i. Primitive Values = for storing simple values
// ii. Reference Values = for storing complex objects; also called non-primitive types 

public class Types {
    public static void main(String[] args) {
        byte age = 30;
        long viewCount = 3_200_354_677L;
        float price = 10.00F;
        char letter = 'A';
        boolean isEligible = true;
        System.out.println("Yes");
    }
} 


// Type         Bytes          Range
//byte            1         [-128, 127]
//short           2         [-32k, 32k]
//int             4          [-2B, 2B]
//long            8
//  -- types taht stores dec:
//float           4
//double          8
//char            2            A,B,C...
//boolean         1           true/false
