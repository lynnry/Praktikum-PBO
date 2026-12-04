class MataKuliah {
    String kode;
    String nama;

    MataKuliah(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
    }

    void tampilkanMataKuliah() {
        System.out.println("Mata Kuliah: " + kode + " - " + nama);
    }
}