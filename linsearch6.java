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
public class linsearch6 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the size of the array");
        int n= sc.nextInt();
        int i;
        int [] arr= new int[n];
        System.out.println("Enter the array elements.");
        for (i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Enter the elrment to be searched.");
        int key= sc.nextInt();
        for (i=0; i<n; i++){
            if (arr[i]==key){
                System.out.println("The element is at " +i+ " index.");
            }
        }
    }
}
