/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q1;

/**
 *
 * @author root
 */
public class Rectangle extends Shape{
    
    public int length;
    public int width;

    public Rectangle(int len, int wid, String col) {
        super(col);
        this.length=len;
        this.width=wid;
    }
    
    @Override
    public double getArea(){
        return length * width;
    }
    
    @Override
    public String toString(){
        return "area of rectangle =" + getArea() + "with their color =" + color;
    }
    
    
    
}
