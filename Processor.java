/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package processor;

/**
 *
 * @author msi 14
 */
public class Processor { 
    public String merk;
    public double cache;
    public double clock;
    
    public Processor(){
    }
    
    public Processor( String me,double ca, double cl){
        merk = me;
        cache = ca;
        clock = cl;
    }
    
    public void tampilData(){
        System.out.println("Merk Processor = "+merk);
        System.out.println("Cache Memory = "+cache);
        System.out.println("kecepatan Clock = "+clock);
    }
}
