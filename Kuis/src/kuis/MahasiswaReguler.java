/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kuis;

/**
 *
 * @author Lab Informatika
 */
public class MahasiswaReguler extends Mahasiswa implements Penilaian{
    
    private int nilai[];
    
    @Override
    public void TampilkanData(String nama){
        String namamhs = nama;
            System.out.println("NAMA MAHASISWA ADALAH : " + namamhs);
              
    }
    
    /**
     *
     * @param nilai
     * @param data
     */
    @Override
    public void inputNilai(int[] nilai, int data) {
 for(int i = 0; i < data; i ++){
 // isi kondisi throw
     System.out.println("isi nilai kedalam array"+nilai[i]);
 this.setNilai(nilai);
 
 }
}
    
   public void hitungNilaiAkhir() {
 int nilaiAkhir = 0;
 int[] addNilai = this.getNilai();
 for(int i = 0; i < this.getNilai().length; i ++){
 // masukan operasi penambahan nilai
     System.out.println("isi nilai"+addNilai[i]);
 }
 // tampilkan nilai akhir
       System.out.println("nilai akhirnya Adalah:"+nilaiAkhir);
 }

    private void setNilai(int[] nilai) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private int[] getNilai() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    
    
}
