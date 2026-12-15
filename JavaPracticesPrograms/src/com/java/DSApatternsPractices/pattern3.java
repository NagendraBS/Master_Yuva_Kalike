package com.java.DSApatternsPractices;

public class pattern3 {

    public static void main(String[] args) {
        pattern3(5);
    }
    private static void pattern3(int n){
        for(int i = 1; i <= n; i++){

            for(int j = 1; j <= i  ; j++){
                System.out.print( i + " ");
            }

            System.out.println();

        }

    }

}

//    output :
//
//        1
//        2 2
//        3 3 3
//        4 4 4 4
//        5 5 5 5 5