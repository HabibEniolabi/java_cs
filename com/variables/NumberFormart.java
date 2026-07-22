package com.variables;

import java.text.NumberFormat;

public class NumberFormart {
    public static void main(String[] args) {
       NumberFormat currency =  NumberFormat.getCurrencyInstance();
       String result = currency.format(123456.765);
       NumberFormat percent =  NumberFormat.getPercentInstance();
       String perse = percent.format(0.4);

       System.out.println(result);
       System.out.println(perse);
    }
}
