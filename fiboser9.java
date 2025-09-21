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
public class fiboser9 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the last number of the series.");
        int n= sc.nextInt();
        int a= 0, b=1;
        System.out.println("The series is ");
        for (int i=0; i<n; i++){
           int c= a+b;
            a = b;
            b = c;
            c = a;
            System.out.println(a);
        } 
    }
}
