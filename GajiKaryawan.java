import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class GajiKaryawan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array gaji pokok (A, B, C)
        long[] gaji = {5000000, 6500000, 9500000};

        // Array persen lembur
        int[] lembur = {30, 32, 34, 36, 38};

        // Format Rupiah Indonesia
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

        // Input golongan
        System.out.print("Masukkan Golongan (A/B/C): ");
        char golongan = input.next().toUpperCase().charAt(0);

        // Tentukan index gaji
        int indexGaji = -1;

        if (golongan == 'A') {
            indexGaji = 0;
        } else if (golongan == 'B') {
            indexGaji = 1;
        } else if (golongan == 'C') {
            indexGaji = 2;
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }

        long gajiPokok = gaji[indexGaji];

        // Input jam lembur
        System.out.print("Masukkan jumlah jam lembur: ");
        int jam = input.nextInt();

        // Tentukan index lembur
        int indexLembur;

        if (jam == 1) {
            indexLembur = 0;
        } else if (jam == 2) {
            indexLembur = 1;
        } else if (jam == 3) {
            indexLembur = 2;
        } else if (jam == 4) {
            indexLembur = 3;
        } else {
            indexLembur = 4; // >= 5 jam
        }

        // Hitung gaji lembur
        double persen = lembur[indexLembur];
        double gajiLembur = (persen / 100) * gajiPokok;

        double totalGaji = gajiPokok + gajiLembur;

        // Output
        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Gaji Pokok    : " + rupiah.format(gajiPokok));
        System.out.println("Persen Lembur : " + persen + "%");
        System.out.println("Gaji Lembur   : " + rupiah.format(gajiLembur));
        System.out.println("Total Gaji    : " + rupiah.format(totalGaji));

        input.close();
    }
}