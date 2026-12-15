package com.java.DSApatternsPractices;

public class pattern7 {

    public static void main(String[] args) {
        pattern7(5);

    }

    private static void pattern7(int n){

        for(int i = 0;  i < n ; i++){

            // spaces
            for(int j=0; j < i ;j++){
                System.out.print(".");
            }

            // stars
            for(int j = 0; j < (2*n - (2*i +1)) ; j++){
                System.out.print("*");

            }

            //spaces
            for(int j=0; j < i ;j++){
                System.out.print(".");
            }

            System.out.println();


        }

    }

}

//output :
//
//        *********
//        .*******.
//        ..*****..
//        ...***...
//        ....*....