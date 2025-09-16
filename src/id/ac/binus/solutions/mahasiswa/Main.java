package id.ac.binus.solutions.mahasiswa;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    int max = 5;
    Scanner in = new Scanner(System.in);
    List<Mahasiswa> mahasiswaList = new ArrayList<>();

    public Main() {
        for (int i = 0; i < max; i++) {
            System.out.println("Nama mahasiswa ke-" + (i + 1) + " adalah: ");
            String nama = in.next();
            System.out.println("NIM mahasiswa ke-" + (i + 1) + " adalah: ");
            String nim = in.next();
            List<Kuliah> mataKuliahList = new ArrayList<>();

            for (int j = 0; j < max; j++) {
                System.out.print("Matakuliah ke-" + (j + 1) + ": ");
                in.nextLine();
                String mataKuliah = in.nextLine();
                System.out.print("SKS ke-" + (j + 1) + ": ");
                int sks = in.nextInt();
                System.out.print("Nilai ke-" + (j + 1) + ": ");
                int nilai = in.nextInt();
                mataKuliahList.add(new Kuliah(mataKuliah, sks, nilai));
            }
            mahasiswaList.add(new Mahasiswa(max, nim, nama, mataKuliahList));
        }

        System.out.println("\nHere are the students: ");
        for (Mahasiswa mahasiswa : mahasiswaList) {
            mahasiswa.showAllMahasiswa();
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
