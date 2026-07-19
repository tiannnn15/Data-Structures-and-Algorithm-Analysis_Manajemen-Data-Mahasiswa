//calass node untuk menyimpan data mahasiswa
class Node { 
    private String nim;
    private String nama;
    private int nilai;
    private Node next; 
 
    //untuk membuat node baru
    Node(String nim, String nama, int nilai) { 
        this.nim = nim;
        this.nama = nama;
        this.nilai = nilai;
        this.next = null; 
    } 

    //getter
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public int getNilai() {
        return nilai;
    }

    public Node getNext() {
        return next;
    }

    //setter
    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNilai(int nilai) {
        this.nilai = nilai;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}

class SingleLinkedList {
    private Node head; //head menunjuk ke elemen pertama dalam Linked List  
    
    //menambahkan data mahasiswa di akhir linked list
    void addData(String nim, String nama, int nilai) {
        Node newNode = new Node(nim, nama, nilai); 
        if (head == null) { 
            head = newNode;  //jika linked list kosong, node baru menjadi head 
        } else { 
            Node current = head; 
            while (current.getNext() != null) {  //menelusuri hingga node terakhir 
                current = current.getNext(); 
            } 
        current.setNext(newNode);  //node terakhir menunjuk ke node baru 
        } 
    }

    //menghapus data mahasiswa berdasarkan nim
    void deleteData(String nim) {
        //pengecekan apakah linked list kosong
        if (head == null) {
            System.out.println(">> Tidak ada data mahasiswa (Kosong)");
            return;
        }

        //pengecekan apakah data yang dihapus adalah head
        if (head.getNim().equalsIgnoreCase(nim)) {
            System.out.println(">> Data berhasil dihapus.");
            head = head.getNext();
            return;
        }

        //pointer untuk pencarian
        Node previous = head;
        Node current = head.getNext();

        //pencarian nim pada linked list
        while (current != null) {
            if (current.getNim().equalsIgnoreCase(nim)) { //pengecekan jika nim sama/ditemukan
                previous.setNext(current.getNext()); //menghubungkan node sebelumnya menuju ke node setelah current
                System.out.println(">> Data berhasil dihapus.");
                return;
            }
            previous = current; //memindahkan ke current
            current = current.getNext(); //memindahkan ke node selanjutnya
        }
        System.out.println(">> Data yang ingin dihapus tidak ditemukan!");
    }

    //untuk update nilai mahasiswa berdasarkan nim
    void updateData(String nim, int nilaiBaru) {
        //pengecekan apakah linked list kosong
        if (head == null) {
            System.out.println(">> Tidak ada data mahasiswa (Kosong)");
            return;
        }

        Node current = head;
        //pencarian nim pada linked list
        while (current != null) {
            if (current.getNim().equalsIgnoreCase(nim)) { //pengecekan jika nim sama/ditemukan
                current.setNilai(nilaiBaru); //mengubah nilai mahasiswa
                System.out.println(">> Mengupdate nilai mahasiswa ("+ current.getNama() + " -> " + nilaiBaru + ")");
                return;
            }
            current = current.getNext(); //pindah ke node berikutnya
        }
        System.out.println(">> Data yang ingin diupdate tidak ditemukan!");
    }

    //untuk menampilkan seluruh data mahasiswa
    void displayData() {
        Node current = head;
        if (head == null) { //pengecekan apakah linked list kosong
            System.out.println(">> Tidak ada data mahasiswa (Kosong)");
            return;
        }
        int no = 1;
        System.out.println("\nDaftar Mahasiswa : ");
        while (current != null) {
            System.out.println(no + ". " + "NIM : " + current.getNim() + ",  Nama : " + current.getNama() + ",  Nilai : " + current.getNilai());
            no++;
            current = current.getNext(); //pindah ke node berikutnya
        }
    }
}