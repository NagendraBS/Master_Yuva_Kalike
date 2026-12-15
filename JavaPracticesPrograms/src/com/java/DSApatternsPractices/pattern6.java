package com.java.DSApatternsPractices;

public class pattern6 {
    public static void main(String[] args) {

        pattern6(5);

    }

    public static void pattern6(int n) {

        for (int i = 0; i < n; i++) {

         // Space
            for (int j = 0; j < (n - i - 1); j++) {
                System.out.print(".");
            }

            //stars
        for(int j = 0; j < (2 * i + 1)  ;j++){
            System.out.print("*");
        }

            // Space
            for (int j = 0; j < (n - i - 1); j++) {
                System.out.print(".");
            }

            System.out.println();

        }
    }

}

//          output :

//        ....*....
//        ...***...
//        ..*****..
//        .*******.
//        *********