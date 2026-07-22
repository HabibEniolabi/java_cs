package com.variables;

public class Arrays {
    public static void main(String[] args){
        int[] numbers = new int[5]; //Single Dimensional Array
        int[][] number = new int[2][3]; //Multi Dimensional Array

        int[][] numb ={ {1, 2, 3}, {4, 5, 6} };

        numbers[0] = 1;
        numbers[1] = 2;

        number[0][0] = 1;

        System.out.println(java.util.Arrays.toString(numbers));
        System.out.println(java.util.Arrays.deepToString(numb));
        System.out.println(java.util.Arrays.deepToString(number)); //DeeptoString is used to craete a multi-dimensional array
    }
}
