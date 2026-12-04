class Kucing extends Hewan {
    public Kucing(String nama) {
        super(nama, "Kucing");
    }

    @Override
    public void suara() {
        System.out.println("Mengeong");
    }
}