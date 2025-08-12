package com.mycompany.proyecto1;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class Proyecto1 {

    public static void main(String[] args) {
        //programa que pide 3 numeros y los clasifica del mayor al menor
        int num1, num2, num3;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese 3 numeros ");
        num1=lector.nextInt();
        num2=lector.nextInt();
        num3=lector.nextInt();
         //********calculo del numero mayor***********
        if (num1>num2 & num1>num3){
            System.out.println("El numero mayor es "+num1);
        } else if(num2>num1 & num2>num3  ){
            System.out.println("El numero mayor es "+num2);
        }else if(num3>num1 & num3>num2  ){
            System.out.println("El numero mayor es "+num3);
        } 
         //********calculo del numero de medio*********
        if (num1>num2 & num1<num3){
            System.out.println("El numero medio es "+num1);
        } else if(num2>num1 & num2<num3  ){
            System.out.println("El numero medio es "+num2);
        }else if(num3>num1 & num3<num2  ){
            System.out.println("El numero medio es "+num3);
        }
         //********calculo del numero de menor**********
        if (num1<num2 & num1<num3){
            System.out.println("El numero menor es "+num1);
        } else if(num2<num1 & num2<num3  ){
            System.out.println("El numero menor es "+num2);
        }else if(num3<num1 & num3<num2  ){
            System.out.println("El numero menor es "+num3);
        //proyecto terminado desde la maquina virtual
        }
    }
}
//cambios desde computadora principal - prueba

