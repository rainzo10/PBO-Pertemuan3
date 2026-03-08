/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan2;

/**
 *
 * @author ramadhanfahmy6
 */
public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu2 ks = new KonversiSuhu2();

        System.out.println("100 C ke Fahrenheit : " + ks.celciusToFahrenheit(100));
        System.out.println("100 C ke Reamur     : " + ks.celciusToReamur(100));
        System.out.println("212 F ke Reamur     : " + ks.fahrenheitToReamur(212));
    }
}
