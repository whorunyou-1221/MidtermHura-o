package huranomidterm;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Array {
    Object[] lists;
    int count;
    
    public Array(Object[] lists){
        this.lists =lists;
        count = 0;          
    }
    
    public void addElement(Object o){
    lists[count] = o;
    count += 1;
    }
    
     
    public void delete(){
        count -= 1;
        lists[count] = null;
    }
    
   
    
    public void showAllElement(){
        for (Object list : lists){
            if (list != null){
                System.out.println(list);
            }
        }      
    }
        
    public int findElement(Object o){
        for (int i = 0; i < count; i++) {
            if (o == lists[i]){
                return i;
            }
        }
        return -1;
    }

}
