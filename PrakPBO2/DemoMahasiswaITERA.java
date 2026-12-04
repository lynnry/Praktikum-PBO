public class DemoMahasiswaITERA {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa ("Syahid Amanullah", "124140174", "Informatika", 5);
        Mahasiswa m2 = new Mahasiswa ("Aulia Rahmania Falah", "125140204", "Informatika", 3);
        Mahasiswa m3 = new Mahasiswa ("Anto", "12767676767", "Informatika", 12);

        m1.tampilkanData();
        m1.sapa();

        System.out.println();

        m2.tampilkanData();
        m2.sapa();

        System.out.println();
        
        m3.tampilkanData();
        m3.sapa();
    }
}