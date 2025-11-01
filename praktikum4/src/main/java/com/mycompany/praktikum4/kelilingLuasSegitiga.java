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
public class kelilingLuasSegitiga {
    public static void main(String[] args) {
        Scanner segitiga = new Scanner(System.in);
        double xa,ya,xb,yb,xc,yc,a,b,c,luas,keliling,s;
        
        System.out.print("Masukan nilai absis (x) titik A : ");
        xa = segitiga.nextDouble();
        System.out.print("Masukan nilai ordinat (y) titik A : ");
        ya = segitiga.nextDouble();
        
        System.out.println("-----------------------------------");
        
        System.out.print("Masukan nilai absis (x) titik B : ");
        xb= segitiga.nextDouble();
        System.out.print("Masukan nilai ordinat (y) titik B : ");
        yb = segitiga.nextDouble();
        
        System.out.println("-----------------------------------");
        
        System.out.print("Masukan nilai absis (x) titik C : ");
        xc = segitiga.nextDouble();
        System.out.print("Masukan nilai ordinat (y) titik C : ");
        yc = segitiga.nextDouble();
        
        System.out.println("-----------------------------------");
        
        a = Math.sqrt(Math.pow(xb-xa, 2) + Math.pow(yb-ya, 2));
        b = Math.sqrt(Math.pow(xc-xb, 2) + Math.pow(yc-yb, 2));
        c = Math.sqrt(Math.pow(xa-xc, 2) + Math.pow(ya-yc, 2));
        
        keliling = a + b + c;
        s = keliling/2.0;
        luas = Math.sqrt(s * (s - a) * (s-b) * (s-c));
        
        System.out.println("Jarak titik A dan B : " +a);
        System.out.println("Jarak titik A dan C : " +b);
        System.out.println("Jarak titik B dan C : " +c);
        System.out.println("Keliling segitiga   : " +keliling);
        System.out.println("Keliling setengah segitiga : " +s);
        System.out.println("Luas segitiga       : " +luas);


    }
}
