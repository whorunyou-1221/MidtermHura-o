package huranomidterm;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Guitar {
    public Object name;
    public double price;
    public String weight;
    public Object types;
    
    public Guitar(String name, int price, String weight, int types) {
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.types = types;
    }
     public String toString(){
        String info = String.format("Name: %s \n"
                + "Price: %.2f \n"
                + "Weight: %.2f \n"
                + "types: %s \n", name, price, weight, types);
        return info;
     }
}
