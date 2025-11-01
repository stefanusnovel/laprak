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
public class fungsiDistribusi {
    public static void main(String[] args) {
        Scanner distribusi = new Scanner(System.in);
        double bagian1, bagian2, fx, pi;
        int nilai1,nilai2,nilai3;
        System.out.print("Masukan nilai x : ");
        nilai1 = distribusi.nextInt();
        System.out.print("Masukan nilai mu : ");
        nilai2 = distribusi.nextInt();
        System.out.print("Masukan nilai sigma : ");
        nilai3 = distribusi.nextInt();
        
        pi = 3.14;
        bagian1 = 1.0 / (nilai3 * Math.sqrt(2*pi));
        bagian2 = Math.exp(-0.5*Math.pow((nilai1-nilai2)/nilai3,2));
        fx = bagian1*bagian2;
        
        System.out.println("f(x) : " +fx);
    }
}
