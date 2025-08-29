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
public class RelasiMahasiswaMain {
    public static void main(String[]args){
        Matakuliah mk1 = new Matakuliah("OOP", 7);
        Matakuliah mk2 = new Matakuliah("Basis Data", 6);
        Matakuliah mk3 = new Matakuliah("Bahasa Inggris", 3);
        Matakuliah mkArr[] = {mk1, mk2, mk3};
        Mahasiswa mhs = new Mahasiswa("Raisa", mkArr);
        mhs.tampilData();
    }
}

