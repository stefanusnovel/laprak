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
public class volumeLuasKerucut {
    public static void main (String [] agrs){
        Scanner kerucut = new Scanner (System.in);
        int r, tinggi;
        double pi,volume,luas;
        System.out.print("Masukan jari-jari kerucut : ");
        r = kerucut.nextInt();
        System.out.print("Masukan nilai tinggi kerucut : ");
        tinggi = kerucut.nextInt();
        pi = 3.14;
        volume = (1.0/3)*pi*r*r*tinggi;
        luas = pi*r*r + pi *r*r *tinggi;
        System.out.println("Volume kerucut dengan jari-jari "+r+" dan tinggi "+tinggi+" adalah : " +volume);
        System.out.println("Luas kerucut dengan jari-jari "+r+" dan tinggi "+tinggi+" adalah : " +luas);
    }
}
