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
public class idealBerat {
    public static void main(String [] agrs){
        Scanner bmi = new Scanner(System.in);
        int tinggi, beratIdeal;
        String nama;
        System.out.print("Nama anda : ");
        nama = bmi.nextLine();
        System.out.print("Tinggi anda (Cm) : ");
        tinggi = bmi.nextInt();
        beratIdeal = tinggi - 100;
        System.out.print("Berat ideal anda adalah (Kg): " +beratIdeal);
    }
}
