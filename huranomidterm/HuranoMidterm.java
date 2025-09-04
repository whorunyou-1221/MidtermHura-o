/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package huranomidterm;

/**
 *
 * @author User
 */
public class HuranoMidterm {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
  
        Guitar f1 = new Guitar ("Acoustic Guitar", 400, "Acoustic",1);
        Guitar f2 = new Guitar ("Electric Guitar", 700, "Electric",1);
        Guitar f3 = new Guitar ("Bass Guitar", 800, "Bass",1);
     
        Guitar[] guitar = new Guitar[100];
        Array arr = new Array(guitar);
        
        arr.addElement(f1);
        arr.addElement(f2);
        arr.addElement(f3);
        arr.showAllElement();
}
}


