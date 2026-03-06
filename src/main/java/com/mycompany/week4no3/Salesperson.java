/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4no3;

/**
 *
 * @author firon
 */
public class Salesperson implements Comparable<Salesperson>
{
    private String firstName;
    private String lastName;
    private int totalSales;

    public Salesperson(String first, String last, int sales)
    {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    public int compareTo(Salesperson other)
    {
        if (totalSales < other.totalSales)
            return -1;
        else if (totalSales > other.totalSales)
            return 1;
        else
        {
            String name = lastName + firstName;
            String otherName = other.lastName + other.firstName;

            return name.compareTo(otherName);
        }
    }

    public String toString()
    {
        return firstName + " " + lastName + " : " + totalSales;
    }

    String getFirstName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}