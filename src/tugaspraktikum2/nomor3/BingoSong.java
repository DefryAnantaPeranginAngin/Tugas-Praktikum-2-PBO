package tugaspraktikum2.nomor3;

/**
 *
 * @author Defry Ananta
 */

public class BingoSong {
    private String word = "BINGO"; // Maka word.length = 5

    // Constructor
    public BingoSong() {
        singSong();
    }

    // Method untuk mencetak lagu
    private void singSong() {
        for (int i = 0; i <= word.length(); i++) { // Perulangan dari i=0 meningkat sampai i <=5
            // Cetak bagian awal lagu
            System.out.println("There was a farmer who had a dog,");
            System.out.println("And Bingo was his name-o.");

            // Ulang 3 kali pola huruf (atau clap)
            for (int j = 0; j < 3; j++) {
                printClap(i); // i disini parameter yang mewakili nilai clapCount
            }

            // Cetak bagian akhir lagu
            System.out.println("And Bingo was his name-o.\n");
        }
    }

    // Method bantu: mengganti huruf awal dengan (clap)
    private void printClap(int clapCount) { // Fungsi ini dipanggil sebanyak 
        StringBuilder line = new StringBuilder();
        /*
        StringBuilder itu dibuat setiap kali method printClap() dipanggil, 
            dipakai untuk merangkai 1 baris lagu, lalu hasilnya langsung dicetak. 
        append() adalah method yang digunakan untuk menambahkan teks 
            (string, char, angka, dll) ke dalam objek StringBuilder.
        */
        for (int k = 0; k < word.length(); k++) {
            if (k < clapCount) {
                line.append("(clap)");
            } else {
                line.append(word.charAt(k));
            }

            if (k < word.length() - 1) {
                line.append("-");
            }
        }

        System.out.println(line.toString());
    }
}