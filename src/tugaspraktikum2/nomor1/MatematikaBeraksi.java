package tugaspraktikum2.nomor1;

/**
 *
 * @author Defry Ananta
 */

// Class MatematikaBeraksi
public class MatematikaBeraksi {
    public static void main(String[] args) {
        // Membuat objek Matematika
        Matematika mtk = new Matematika();

        // Menjalankan method dan menampilkan hasil
        System.out.println("Pertambahan : 20 + 10 = " + mtk.pertambahan(20, 10));
        System.out.println("Pengurangan : 10 - 5 = " + mtk.pengurangan(10, 5));
        System.out.println("Perkalian   : 10 * 3 = " + mtk.perkalian(10, 3));
        System.out.println("Pembagian   : 21 / 2 = " + mtk.pembagian(21, 2));
    }
}