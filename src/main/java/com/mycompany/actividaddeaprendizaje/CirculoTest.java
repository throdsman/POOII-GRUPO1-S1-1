/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividaddeaprendizaje;



/**
 *
 * @author C2A505-23
 */

public class CirculoTest 
{
    private Circulo circle;
    
    public CirculoTest()
    {
        this.circle = new Circulo();
        
        System.out.print(this.circle.toString());
    }
    
    
    public CirculoTest(double rad, String color)
    {
        rad = (rad == 0) ? 6.55 : rad;
        this.circle = new Circulo(rad, color);
        
        System.out.print(this.circle.toString());
    }
    
    public Circulo getCircle()
    {
        return this.circle;
    }
    
    public void setCircle(double rad, String color)
    {
        if (rad == 0)
        {
            this.circle = new Circulo();
        }
        else
        {
            this.circle = new Circulo(rad, color);
        }
    }
}
