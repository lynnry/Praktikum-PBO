class Anjing extends Hewan {
    public Anjing(String nama) {
        super(nama, "Anjing");
    }

    @Override
    public void suara() {
        System.out.println("Menggonggong");
    }
}