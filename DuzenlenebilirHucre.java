public class DuzenlenebilirHucre extends Hucre {
    private boolean kilitli;

    public DuzenlenebilirHucre(int satir, int sutun, int deger) {
        super(satir, sutun, deger);
        this.kilitli = false;
    }

    public void kilitle() {
        this.kilitli = true;
    }

    @Override
    public boolean duzenlenebilirMi() {
        return !kilitli;
    }

    @Override
    public void degerAta(int yeniDeger) {
        if (!kilitli && yeniDeger >= 0 && yeniDeger <= 9) {
            this.deger = yeniDeger;
        }
    }
}