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
public class percepatanScanner {
    public static void main (String [] agrs){
        Scanner lajuMobil = new Scanner(System.in);
        int Vo,a,t;
        double Vt,St;
        System.out.print("Masukan kecepatan awal : ");
        Vo = lajuMobil.nextInt();
        System.out.print("Masukan percepatan : ");
        a = lajuMobil.nextInt();
        System.out.print("Masukan waktu : ");
        t = lajuMobil.nextInt();
        Vt = Vo+a*t;
        St = Vo*t+1/2*a*Math.pow(t,2);
        System.out.println("Jadi kecepatan mobil tersebut adalah = " +Vt);
        System.out.println("Jadi mobil tersebut menempuh jarak sepanjang = " +St);
    }
}
