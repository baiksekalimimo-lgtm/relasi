/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mahasiswa;

/**
 *
 * @author RPL1-20
 */
public class Matakuliah {
      public String namaMk;
    public int sks;
    
    public Matakuliah(){
    }

    public Matakuliah(String na, int sk){
        namaMk = na;
        sks = sk;
    }
    
    public void tampilData(){
        System.out.println("Nama MK = "+namaMk);
        System.out.println("SKS = "+sks);
    }
}
