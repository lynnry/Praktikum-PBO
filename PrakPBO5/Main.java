public class Main {
    public static void main(String[] args) {
        Hewan[] daftarHewan = {
            new Kucing("Kikooo"),
            new Kucing("Rereee"),
            new Anjing("Buddy"),
            new Anjing("Blacky"),
            new Burung("Anto")
        };

        for (Hewan h : daftarHewan) {
            h.tampilkanData();
        }
    }
}