package com.variables;

import java.util.Date;
import java.awt.*;

public class RefTypes {
    public static void main(String[] args){
        Date now = new Date();
        now.getTime();
        Point point1 = new Point(1, 1);
        Point point2 = point1;
        point1.x = 2;
       System.out.println(point1 );
    }
}