/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividaddeaprendizaje;

/**
 *
 * @author C2A505-23
 */

public class Circulo 
{
    private double radio;
    private String color;
    
    public Circulo()
    {
        this.radio = 12.5;
        this.color = "azul";
    }
    
    public Circulo(double rad, String col)
    {
        this.radio = rad;
        this.color = col;
    }
    
    public double getRadio()
    {
        return this.radio;
    }
    
    public String getColor()
    {
        return this.color;
    }
    
    public double getArea()
    {
        final double currentRadius = this.radio;
        return Math.PI * currentRadius * currentRadius;
    }
    
    @Override
    public String toString()
    {
        StringBuilder a = new StringBuilder();
        a.append("Circulo \n");
        a.append("Radio: " + Double.toString(this.getRadio()) + " \n");
        a.append("Area: " + Double.toString(this.getArea()) + "\n");
        
        return a.toString();
    }
}
