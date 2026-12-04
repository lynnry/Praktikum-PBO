class Kucing extends Hewan {
    Kucing(String nama) {
        super(nama);
    }
    @Override 
    void suara() {
        System.out.println(nama + " mengeong : Meow!");
    }
    @Override 
    void tampilInfo() {
        super.tampilInfo();
    }
}