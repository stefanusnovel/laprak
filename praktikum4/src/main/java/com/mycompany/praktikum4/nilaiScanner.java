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
public class nilaiScanner {
   public static void main (String [] agrs){
       Scanner nilaiSekolah = new Scanner(System.in);
       double tugas1, tugas2, tugas3, rataRata;
       System.out.println("SD BHINEKA");
       System.out.println();
       System.out.print("Tugas 1 : ");
       tugas1 = nilaiSekolah.nextInt();
       System.out.print("Tugas 2 : ");
       tugas2 = nilaiSekolah.nextInt();
       System.out.print("Tugas 3 : ");
       tugas3 = nilaiSekolah.nextInt();
       rataRata = (tugas1 + tugas2 + tugas3) / 3;
       System.out.println("Nilai rata-rata : " +rataRata);
   } 
}
