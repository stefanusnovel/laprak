/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum4;

/**
 *
 * @author novel
 */
import java.util.Scanner;
public class nilaiFx {
    public static void main (String [] agrs){
        Scanner nilaiF = new Scanner(System.in);
        double nilai,fungsi;
        System.out.print("Masukan nilai x dimana x adalah bilangan real : ");
        nilai = nilaiF.nextDouble();
        fungsi = 5 + 6 * nilai + 8 * Math.pow(nilai, 2) + 9 * Math.pow(nilai, 3) + 5 * Math.pow(nilai, 4);
        System.out.println("f(x) = 5 + 6 x + 8 x2 + 9 x3 + 5 x4 adalah : " +fungsi);
    }
}
