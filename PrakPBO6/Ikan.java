class Ikan extends Hewan implements Berenang {
    Ikan(String nama) {
        super(nama);
    }
    @Override 
    void suara() {
        System.out.println(nama + " blubuk blubuk");
    }
    @Override 
    public void berenang() {
        System.out.println(nama + " berenang menggunakan sirip");
    }
    @Override 
    void tampilInfo() {
        super.tampilInfo();
    }
}
