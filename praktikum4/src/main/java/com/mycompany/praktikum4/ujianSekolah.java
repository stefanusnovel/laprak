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
public class ujianSekolah {
    public static void main (String [] agrs){
        Scanner nilai = new Scanner(System.in);
        double us1,us2,uas, nilaiFinal;
        System.out.print("Masukan nilai ujian sisipan 1 : ");
        us1 = nilai.nextInt();
        System.out.print("Masukan nilai ujian sisipan 2 : ");
        us2 = nilai.nextInt();
        System.out.print("Masukan nilai ujian akhir semester : ");
        uas = nilai.nextInt();
        nilaiFinal = (0.30 * us1) + (0.30 * us2) + (0.40 * uas);
         System.out.println("NILAI FINAL UJIAN");
                System.out.println("Nilai ujian sisipan 1         : " +us1);
                System.out.println("Nilai ujian sisipan 2         : " +us2);
                System.out.println("Nilai ujian akhir semester    : " +uas);
                System.out.println("_________________________________");
                System.out.println("Jadi nilai finalnya adalah : " +nilaiFinal);
    }
}
