package com.java.DSApatternsPractices;

public class pattern5 {
    public static void main(String[] args) {
        pattern5(5);
    }

    private static void pattern5(int n){

        for(int i = 1; i <= n ;i++){

            for(int j = 1; j < (n - i + 2); j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }

    }
}
