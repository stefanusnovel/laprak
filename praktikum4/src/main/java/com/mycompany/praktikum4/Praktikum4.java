/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.praktikum4;

/**
 *
 * @author novel
 */
import java.util.Scanner;
public class Praktikum4 {

    public static void main(String[] args) {
      Scanner warungMakan = new Scanner(System.in);
       int jumlahMakan, jumlahLauk, jumlahMinum, hargaTotal;
        System.out.println("WARUNG MAKAN RAPAYUPAYU");
        System.out.print("Jumlah makan : ");
        jumlahMakan = warungMakan.nextInt();
        System.out.print("Jumlah lauk  : ");
        jumlahLauk = warungMakan.nextInt();
        System.out.print("Jumlah minum : ");
        jumlahMinum = warungMakan.nextInt();
        System.out.println("_________________");
        hargaTotal = jumlahMakan * 8000 + jumlahLauk * 3000 + jumlahMinum * 2000;
        System.out.println("Harga total : " +hargaTotal);
      
    }
}
