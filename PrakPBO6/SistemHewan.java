public class SistemHewan {
    public static void main(String[] args) {
        Hewan[] daftarHewan = {
            new Ikan("Kikoo"),
            new Ikan("Redutt"),
            new Burung("Rio"),
            new Burung("Lizzy"),
        };
        for (Hewan h : daftarHewan) {
            h.tampilInfo();
            h.suara();
            if (h instanceof Terbang) {
                Terbang t = (Terbang) h;
                t.terbang();
            }
            else {
                Berenang p = (Berenang) h;
                p.berenang();
            }
            System.out.println("------------------------");
        }

    }
}
