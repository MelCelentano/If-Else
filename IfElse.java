
package com.mycompany.ifelse;

import java.util.Scanner;
public class IfElse {

    public static void main(String[] args) {
     Scanner scanner = new Scanner (System.in);
     
     System.out.println("Digite um número inteiro");
     int numero = scanner.nextInt();
     
     if (numero > 0) {
        System.out.println("O número é positivo");
        
        if (numero % 2 == 0){
            System.out.println("é par"); }
            else {
                    System.out.println("É impar");
                    }
        
     
     }  else {
         System.out.println("O número é zero");
     }
     scanner.close ();
    }
}
