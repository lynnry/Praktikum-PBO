class Mahasiswa {
    private String nama;
    private String nim;
    private int semester;
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setSemester(int semester) {
        if (semester > 0) {
            this.semester = semester;
        }
    }

    public void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);
        System.out.println("Semester : " + semester);
    }

}


