import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SingleLinkedList list = new SingleLinkedList();
        long waktuAdd = 0;
        long waktuDelete = 0;
        long waktuUpdate = 0;
        long waktuDisplay = 0;
        list.addData("IT101", "Tika", 85);
        list.addData("IT102", "Adi", 95);

        int menu;
        do {
            System.out.println("\n===== MANAJEMEN DATA MAHASISWA =====");
            System.out.println("1. Tambah Data Mahasiswa");
            System.out.println("2. Hapus Data Mahasiswa");
            System.out.println("3. Update Nilai Mahasiswa");
            System.out.println("4. Lihat Daftar Mahasiswa");
            System.out.println("5. Exit");
            System.out.print("Pilih menu : ");
            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:

                    System.out.print("Masukkan NIM : ");
                    String nim = input.nextLine();

                    System.out.print("Masukkan Nama : ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan Nilai : ");
                    int nilai = input.nextInt();

                    long startAdd = System.nanoTime();

                    list.addData(nim, nama, nilai); //memanggil method untuk menambahkan data mahasiswa

                    long endAdd = System.nanoTime();
                    waktuAdd = endAdd - startAdd; //menghitung waktu eksekusi

                    System.out.println(">> Data mahasiswa berhasil ditambahkan.");
                    break;

                case 2:

                    System.out.print("Masukkan NIM : ");
                    String deleteMhs = input.nextLine();

                    long startDelete = System.nanoTime();

                    list.deleteData(deleteMhs); //memanggil method untuk menghapus data mahasiswa berdasarkan NIM

                    long endDelete = System.nanoTime();
                    waktuDelete = endDelete - startDelete; //menghitung waktu eksekusi

                    break;

                case 3:

                    System.out.print("Masukkan NIM : ");
                    String updateMhs = input.nextLine();
                    System.out.print("Masukkan Nilai Baru : ");
                    int updateNilai = input.nextInt();

                    long startUpdate = System.nanoTime();

                    list.updateData(updateMhs, updateNilai); //memanggil method untuk mengupdate nilai mahasiswa berdasarkan NIM

                    long endUpdate = System.nanoTime();
                    waktuUpdate = endUpdate - startUpdate; //menghitung waktu eksekusi

                    break;

                case 4:

                    long startDisplay = System.nanoTime();  

                    list.displayData(); //memanggil method untuk menampilkan seluruh data mahasiswa

                    long endDisplay = System.nanoTime();
                    waktuDisplay = endDisplay - startDisplay; //menghitung waktu eksekusi

                    break;

                case 5:

                    System.out.println("\n>> Keluar...\n");

                    System.out.println("----- HASIL WAKTU EKSEKUSI -----");
                    System.out.println("Add Data     : " + waktuAdd + " ns");
                    System.out.println("Delete Data  : " + waktuDelete + " ns");
                    System.out.println("Update Data  : " + waktuUpdate + " ns");
                    System.out.println("Display Data : " + waktuDisplay + " ns");

                    break;

                default:

                    System.out.println(">> Menu yang anda masukkan salah!");

            }
        } while (menu != 5);

        input.close();
    }
}