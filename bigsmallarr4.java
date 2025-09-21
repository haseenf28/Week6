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
public class bigsmallarr4 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the size of the array");
        int n= sc.nextInt();
        System.out.println("Enter the elements of the array");
        int [] arr= new int[n];
        int small= arr[0];
        int big= arr[0];
        for (int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        
            if (arr[i]>big){
                big = arr[i];
            }
            if (arr[i]<small){
                small = arr[i];
            }
        }
        System.out.println("The minimum element is " +small);
        System.out.println("The maximum element is " +big);
    }
}
