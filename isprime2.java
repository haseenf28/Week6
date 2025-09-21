/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week6;

import java.util.*;

/**
 *
 * @author HP
 */
public class isprime2 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the number");
        int n= sc.nextInt();
        int c=0;
        for (int i= 1; i<=n/2; i++){
            if (n%i==0){
                c++;
            }
        }
        if (c<=2){
            System.out.println("It is a prime number.");
        }
        else{
            System.out.println("It is not a prime number.");
        }
    }
}

