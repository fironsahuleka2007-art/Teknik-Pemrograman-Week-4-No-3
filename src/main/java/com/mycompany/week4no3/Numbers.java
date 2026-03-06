/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4no3;

/**
 *
 * @author firon
 */
import java.util.Scanner;

public class Numbers
{
    public static void main(String[] args)
    {
        int SIZE;
        Scanner scan = new Scanner(System.in);

        System.out.print("How many numbers? ");
        SIZE = scan.nextInt();

        Integer[] numbers = new Integer[SIZE];

        for (int i = 0; i < SIZE; i++)
        {
            System.out.print("Enter number: ");
            numbers[i] = scan.nextInt();
        }

        Sorting.selectionSort(numbers);

        System.out.println("Sorted numbers:");

        for (int i = 0; i < SIZE; i++)
        {
            System.out.println(numbers[i]);
        }
    }
}