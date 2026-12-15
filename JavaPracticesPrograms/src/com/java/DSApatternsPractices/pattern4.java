package com.java.DSApatternsPractices;

public class pattern4 {
    public static void main(String[] args) {
        pattern4(5);
    }

    public static void pattern4(int n){
        for(int i = 0; i <= n  ;i++){

            for(int j = 1; j < (n - i +1 )  ;j++){
                System.out.print("* ");
            }
             System.out.println();

        }

    }

}

//          output :
//
//        * * * * *
//        * * * *
//        * * *
//        * *
//        *