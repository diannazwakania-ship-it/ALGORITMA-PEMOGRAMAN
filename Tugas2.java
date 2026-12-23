import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.class);
        
        System.out.println("=== PROGRAM PENGHITUNG GAJI KARYAWAN ===");
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        String golongan = input.next().toUpperCase();
        
        System.out.print("Masukkan Jumlah Jam Lembur: ");
        int jamLembur = input.nextInt();
        
        long gajiPokok = 0;
        double persenLembur = 0;
        
        // Menentukan Gaji Pokok
        if (golongan.equals("A")) {
            gajiPokok = 5000000;
        } else if (golongan.equals("B")) {
            gajiPokok = 6500000;
        } else if (golongan.equals("C")) {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid!");
            return;
        }
        
        // Menentukan Persentase Lembur
        if (jamLembur == 0) {
            persenLembur = 0;
        } else if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            System.out.println("Jam lembur tidak valid!");
            return;
        }
        
        // Hitung Total
        long gajiLembur = (long) (gajiPokok * persenLembur);
        long totalPenghasilan = gajiPokok + gajiLembur;
        
        // Output
        System.out.println("\n=======================================");
        System.out.println("Gaji Pokok (Golongan " + golongan + ") : Rp " + gajiPokok);
        System.out.println("Gaji Lembur (" + jamLembur + " Jam)      : Rp " + gajiLembur);
        System.out.println("---------------------------------------");
        System.out.println("TOTAL PENGHASILAN         : Rp " + totalPenghasilan);
        System.out.println("=======================================");
        
        input.close();
    }
}
