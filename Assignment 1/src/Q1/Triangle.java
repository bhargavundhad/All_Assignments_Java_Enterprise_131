/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q1;

/**
 *
 * @author root
 */
public class Triangle extends Shape{

    public int base;
    public int height;
    
    public Triangle(int bas, int he, String col) {
        super(col);
        this.base=bas;
        this.height=he;
    }
   
    @Override
    public double getArea(){
        return base * height * 0.5;
    }
    
    @Override
    public String toString(){
        return "area of rectangle =" + getArea() + "with their color =" + color;
    }
    
}
