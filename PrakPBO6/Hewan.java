abstract class Hewan {
    String nama;
    Hewan(String nama) {
        this.nama = nama;
    }
    abstract void suara();
    void tampilInfo() {
        System.out.println("Nama : " + nama);
    }
}