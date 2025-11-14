/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.classfinal;
import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class ClassFinal {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        double nota;
        
        System.out.println("Ingrese su nota: ");
        
        Scanner capturanota = new Scanner(System.in);
        nota = capturanota.nextDouble();
        
        System.out.println("Su nota es mierda: " + nota);
        
        if (nota == 3) {
            System.out.println("Ganaste");
        }
        
        else {
            System.out.println("Malparido yaper");
        }
        
        int opcion;
        System.out.println("Elegir estado civil");
        
        System.out.println("1: casado 2: separado 3: viuda 4:Divorciado 5: otro");
        Scanner capturaestado = new Scanner(System.in);
        opcion = capturaestado.nextInt();
        
        String estadocivil = "";
        switch(opcion)
        {
            case 0:
                estadocivil = "Valor no especificado";
            break;
            
            case 1:
                estadocivil = "casado";
            break;
            
            case 2:
                estadocivil = "separado";
            break;
            
            case 3:
                estadocivil = "viuda";
            break;
            
            case 4:
                estadocivil = "divorciado";
            break;
            
            case 5:
                estadocivil = "otro";
            break;
            
            default:
                estadocivil = " Elija una opcion que esta entre 1, 2 ,3 ,4, 5";
         
            
        }
        
           System.out.println("Su estado civimierda es : " + estadocivil);
           
           
int suma =0;
int i  =0;
while (suma <= 100){
    i++;
    suma=suma+i;
    }
System.out.println("La suma de i=1." +i+" es "+suma);
    }
}
