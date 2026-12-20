public class SabitHucre extends Hucre {
    public SabitHucre(int satir, int sutun, int deger) {
        super(satir, sutun, deger);
    }

    @Override
    public boolean duzenlenebilirMi() {
        return false;
    }

    @Override
    public void degerAta(int yeniDeger) {
        // Sabit hücre değiştirilemez
    }
}