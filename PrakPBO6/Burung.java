class Burung extends Hewan implements Terbang {
    Burung(String nama) {
        super(nama);
    }
    @Override 
    void suara() {
        System.out.println(nama + " berkicau: Cuit... cuit...");
    }
    @Override 
    public void terbang() {
        System.out.println(nama + " terbang dengan mengepakkan sayap.");
    }
    @Override 
    void tampilInfo() {
        super.tampilInfo();
    }
}