class Hewan {
    String nama;
    String jenis;

    public Hewan(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    public void suara() {
        System.out.println("Hewan bersuara");
    }

    public void tampilkanData() {
        System.out.print("Nama: " + nama + " | Jenis: " + jenis + " | Suara: ");
        suara();
    }
}