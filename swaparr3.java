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
public class swaparr3 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the size of array");
        int n= sc.nextInt();
        System.out.println("Enter the array elements");
        int[] arr= new int [n];
        for (int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Swapping the first and last element");
        int temp= arr[0];
        arr[0]= arr[n-1];
        arr[n-1]= temp;
        for (int i=0; i<n; i++){
            System.out.print(arr[i]+ "  ");
        }
    }
}


