class KelasPraktikum {
    String namaKelas;
    MataKuliah mataKuliah;
    Mahasiswa[] daftarMahasiswa;
    JadwalPraktikum jadwal;

    KelasPraktikum(String namaKelas, MataKuliah mataKuliah, Mahasiswa[] daftarMahasiswa) {
        this.namaKelas = namaKelas;
        this.mataKuliah = mataKuliah;
        this.daftarMahasiswa = daftarMahasiswa;

        this.jadwal = new JadwalPraktikum("Rabu, ",  "13.00 - 15.00");
    }

    void tampilkanInfoKelas() {
        System.out.println("Nama Kelas : " + namaKelas);
        mataKuliah.tampilkanMataKuliah();
        jadwal.tampilkanJadwal();

        System.out.println("Daftar Mahasiswa:");
        for (Mahasiswa m : daftarMahasiswa) {
            m.tampilkanData();
        }
    }
}