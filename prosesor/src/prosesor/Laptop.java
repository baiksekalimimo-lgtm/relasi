/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prosesor;

/**
 *
 * @author RPL1-20
 */
public class Laptop {
    public String merk;
    public Prosesor proc;
    
    public Laptop(){
    }
    public Laptop(String me, Prosesor pr){
    merk = me;
    proc = pr;
    }
    public void tampilData(){
    System.out.println("Merk Laptop = "+merk);
    proc.tampilData();
    }
}
