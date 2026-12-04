class Mahasiswa {
   String nama;
   String nim;
   String prodi;
   int semester;

   Mahasiswa (String nama, String nim, String prodi, int semester) {
    this.nama = nama;
    this.nim = nim;
    this.prodi = prodi;
    this.semester = semester;
   }

   void tampilkanData() {
    System.out.println("Nama     : " + nama);
    System.out.println("NIM      : " + nim);
    System.out.println("Prodi    : " + prodi);
    System.out.println("Semester : " + semester);
   }

    void sapa() { 
        System.out.println("Halo, saya " + nama + " dari Prodi " + prodi + "."); 
    } 
}
