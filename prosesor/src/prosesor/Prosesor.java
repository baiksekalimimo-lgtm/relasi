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
public class Prosesor {

    public String merk;
    public double cache;
    public double clock;

    public Prosesor() {
    }

    public Prosesor(String me, double ca, double cl) {
        merk = me;
        cache = ca;
        clock = cl;
    }

    public void tampilData() {
        System.out.println("Merk Prosesor = " + merk);
        System.out.println("Cache memori = " + cache);
        System.out.println("Kecepatan Clock = " + clock);

    }
}
