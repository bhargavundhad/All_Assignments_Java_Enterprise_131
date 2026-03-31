/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assignment1;

import Q1.*;

/**
 *
 * @author root
 */
public class Assignment1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//         Upcasting 
        Shape s1 = new Rectangle(15, 25, "Blue");
        Shape s2 = new Triangle(10, 30, "Pink");

//        System.out.println(s1.getArea()); 
//        System.out.println(s2.getArea()); 
//        
        //Downcasting 
        Rectangle r1 = (Rectangle) s1;
        Triangle t1 = (Triangle) s2;

        System.out.println(r1.getArea());
        System.out.println(t1.getArea());
    }
   

}
