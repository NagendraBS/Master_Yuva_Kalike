package com.java.DSApatternsPractices;

public class Pattern_1 {

    public static void main(String[] args) {

        pattern1 (5) ;

    }

    private static void pattern1(int n) {

        for(int i=0; i < n ; i++){

            for(int j=0; j < i + 1 ; j++ ){
                System.out.print("* ");
            }

            System.out.println();
        }

    }

    //output

//            *
//            * *
//            * * *
//            * * * *
//            * * * * *

}
