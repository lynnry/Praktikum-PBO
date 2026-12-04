public class SistemKelasITERA {
    public static void main(String[] args) {
        MataKuliah mk = new MataKuliah("IF221", "Pemrograman Berorientasi Objek");

        Mahasiswa m1 = new Mahasiswa("Syahid", "124140174");
        Mahasiswa m2 = new Mahasiswa("Rere", "125140204");
        Mahasiswa m3 = new Mahasiswa("Amanullah", "118140174");

        m1.ambilMataKuliah(mk);
        m2.ambilMataKuliah(mk);
        m3.ambilMataKuliah(mk);

        System.out.println();

        Mahasiswa[] daftar = {m1, m2, m3};

        KelasPraktikum kelas = new KelasPraktikum("PBO IF-01", mk, daftar);
        kelas.tampilkanInfoKelas();
    }
}
