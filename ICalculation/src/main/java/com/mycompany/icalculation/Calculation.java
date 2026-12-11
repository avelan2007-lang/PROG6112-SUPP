package com.mycompany.icalculation;
        
public class Calculation implements
        ICalculation {
private double price;

public Calculation(double price){
this.price = price; 
}

@Override
public double GetVat(){
return price * 0.15;
}
@Override
public double GetDiscount(){
return price * 0.05;}
@Override
public double GetTotal(){
return (price - GetDiscount()) + GetVat
        ();}
}