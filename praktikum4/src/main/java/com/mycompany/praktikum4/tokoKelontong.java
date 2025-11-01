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
public class tokoKelontong {
    public static void main (String[] agrs){
     Scanner tokoJaya = new Scanner(System.in);
     double harga, barang, discount, hargaSebelum, hargaDiscount, hargaSesudah ;
     harga = 5000;
     discount = 0.20;
        System.out.println("TOKO SERBA ADA");
        System.out.println("Harga barang : " +harga);
        System.out.print("Banyak barang : ");
        barang = tokoJaya.nextDouble();    
     hargaSebelum = harga * barang;
     int hargaSebelum2 = (int)hargaSebelum;
     hargaDiscount = hargaSebelum * discount;
     int hargaDiscount2 = (int)hargaDiscount;
     hargaSesudah = hargaSebelum - hargaDiscount;
     int hargaSesudah2 = (int)hargaSesudah;
        System.out.println("_____________________");
        System.out.println("Harga Sebelum Discount  : " +hargaSebelum2);
        System.out.println("Discount                : " +hargaDiscount2);
        System.out.println("Harga Setelah Discount  : " +hargaSesudah2);
    }
}
