public class HamleKomutu implements Komut {
    private Hucre hucre;
    private int eskiDeger;
    private int yeniDeger;

    public HamleKomutu(Hucre hucre, int yeniDeger) {
        this.hucre = hucre;
        this.eskiDeger = hucre.getDeger();
        this.yeniDeger = yeniDeger;
    }

    @Override
    public void calistir() {
        hucre.degerAta(yeniDeger);
    }

    @Override
    public void geriAl() {
        hucre.degerAta(eskiDeger);
    }
}