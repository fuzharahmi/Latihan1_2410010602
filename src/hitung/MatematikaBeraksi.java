package hitung;

public class MatematikaBeraksi {
    public static void main(String[] args) {

        Matematika fuzha = new Matematika(0, 2); 

        // Tampilkan hasil semua method
        System.out.println("=== Hasil Operasi Matematika ===");
        System.out.println("Penjumlahan  : " + fuzha.setPenjumlahan());
        System.out.println("Pengurangan  : " + fuzha.setPengurangan());
        System.out.println("Perkalian    : " + fuzha.setPerkalian());
        System.out.println("Pembagian    : " + fuzha.setPembagian());
    }
}