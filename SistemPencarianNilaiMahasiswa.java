import java.util.Arrays;
import java.util.Scanner;

public class SistemPencarianNilaiMahasiswa {
    
    // Kelas untuk menyimpan data mahasiswa
    static class Mahasiswa {
        String nama;
        int nilai;
        
        Mahasiswa(String nama, int nilai) {
            this.nama = nama;
            this.nilai = nilai;
        }
        
        @Override
        public String toString() {
            return nama + ": " + nilai;
        }
    }
    
    // Fungsi binary search dengan penghitungan langkah
    public static int[] binarySearchNilai(Mahasiswa[] data, int target) {
        int low = 0;
        int high = data.length - 1;
        int langkah = 0;
        
        while (low <= high) {
            langkah++;
            int mid = (low + high) / 2;
            
            System.out.println("Langkah " + langkah + ":");
            System.out.println("  Low=" + low + ", High=" + high + ", Mid=" + mid);
            System.out.println("  Nilai[" + mid + "] = " + data[mid].nilai + " vs Target=" + target);
            
            if (data[mid].nilai == target) {
                return new int[]{mid, langkah}; // [indeks, jumlah langkah]
            } else if (data[mid].nilai < target) {
                System.out.println("  " + data[mid].nilai + " < " + target + " → cari di kanan");
                low = mid + 1;
            } else {
                System.out.println("  " + data[mid].nilai + " > " + target + " → cari di kiri");
                high = mid - 1;
            }
        }
        
        return new int[]{-1, langkah}; // tidak ditemukan
    }
    
    // Fungsi untuk mengurutkan data mahasiswa berdasarkan nilai
    public static void urutkanData(Mahasiswa[] data) {
        // Menggunakan Bubble Sort untuk mengurutkan berdasarkan nilai
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - 1 - i; j++) {
                if (data[j].nilai > data[j + 1].nilai) {
                    // Tukar posisi
                    Mahasiswa temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Mahasiswa[] mahasiswa = {
            new Mahasiswa("Mutiara", 87),
            new Mahasiswa("Dwi", 90),
            new Mahasiswa("Zia", 95),
            new Mahasiswa("Novi", 89),
            new Mahasiswa("Han", 85),
            new Mahasiswa("Atha", 77)
        };

        System.out.println("=== SISTEM PENCARIAN NILAI MAHASISWA ===\n");
        
        System.out.println("Data Mahasiswa Sebelum Diurutkan:");
        for (Mahasiswa m : mahasiswa) {
            System.out.println(m);
        }

        urutkanData(mahasiswa);
        
        System.out.println("\nData Mahasiswa Setelah Diurutkan (berdasarkan nilai):");
        for (Mahasiswa m : mahasiswa) {
            System.out.println(m);
        }

        System.out.println("\n--- PENCARIAN NILAI ---");
        System.out.print("Masukkan nilai yang ingin dicari: ");
        int nilaiCari = scanner.nextInt();
        
        System.out.println("\nProses Binary Search:");
        int[] hasil = binarySearchNilai(mahasiswa, nilaiCari);
        int indeks = hasil[0];
        int jumlahLangkah = hasil[1];
        
        System.out.println("\n=== HASIL PENCARIAN ===");
        if (indeks != -1) {
            System.out.println("Nilai " + nilaiCari + " DITEMUKAN");
            System.out.println("Indeks ditemukan: " + indeks);
            System.out.println("Detail Mahasiswa:");
            System.out.println("  Nama: " + mahasiswa[indeks].nama);
            System.out.println("  Nilai: " + mahasiswa[indeks].nilai);
        } else {
            System.out.println("Nilai " + nilaiCari + " TIDAK DITEMUKAN");
        }
        System.out.println("Jumlah langkah pencarian: " + jumlahLangkah);
        
        System.out.println("\n=== ANALISIS EFISIENSI ===");
        System.out.println("Jumlah data: " + mahasiswa.length);
        System.out.println("Kompleksitas waktu Binary Search: O(log n)");
        System.out.println("Binary Search vs Linear Search:");
        System.out.println("  - Binary Search: " + jumlahLangkah + " langkah");
        System.out.println("  - Linear Search (rata-rata): " + (mahasiswa.length/2) + " langkah");
        System.out.println("  - Linear Search (worst case): " + mahasiswa.length + " langkah");
        
        scanner.close();
    }
}