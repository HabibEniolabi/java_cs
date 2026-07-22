package com.variables;

public class Casting {
    public static void main(String[] argd) {
        //Implicit casting
        // byte > short > int > long > float > double 
        double x = 1;
        double y = x + 2;  
        String j = "1";
        
        //Explicit casting
        int b = (int)x + 2;  //Explicit casting only works with compatible types
        int z = Integer.parseInt(j) + 2;

        System.out.println(y); 
        System.out.println(b);
        System.out.println(z);
    }
}
