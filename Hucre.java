public abstract class Hucre {
    private int satir;
    private int sutun;
    protected int deger;

    public Hucre(int satir, int sutun, int deger) {
        this.satir = satir;
        this.sutun = sutun;
        this.deger = deger;
    }

    public int getSatir() { return satir; }
    public int getSutun() { return sutun; }
    public int getDeger() { return deger; }

    public abstract boolean duzenlenebilirMi();
    public abstract void degerAta(int yeniDeger);

    @Override
    public String toString() {
        return deger == 0 ? "" : String.valueOf(deger);
    }
}