package com.java.DSApatternsPractices;

import static javax.swing.text.html.HTML.Attribute.N;

public class pattern2 {

    public static void main(String[] args) {
         pattern2(5);

    }

    private static void pattern2(int n){

        for(int i = 1; i <= n  ; i++){

            for(int j = 1 ; j <= i  ; j++){
                System.out.print(j + " ");
            }

            System.out.println();
        }

    }

//    output

//        1
//        1 2
//        1 2 3
//        1 2 3 4
//        1 2 3 4 5

}
