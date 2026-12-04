public class DemoMultiLevelInheritance {
    public static void main(String[] args) {
        GoldenRetriever g1 = new GoldenRetriever();
        g1.nama = "Max";
        g1.umur = 4;
        System.out.println("Nama : " + g1.nama);
        System.out.println("Umur : " + g1.umur + " tahun");
        g1.makan();
        g1.menggonggong();
        g1.berenang();
        g1.mengambil();
    }
}