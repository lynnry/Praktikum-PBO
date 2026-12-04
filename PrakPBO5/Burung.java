class Burung extends Hewan {
    public Burung(String nama) {
        super(nama, "Burung");
    }

    @Override
    public void suara() {
        System.out.println("Berkicau");
    }
}