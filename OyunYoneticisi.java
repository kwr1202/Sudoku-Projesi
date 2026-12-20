import java.util.Stack;

public class OyunYoneticisi {
    private static OyunYoneticisi instance;
    public static final int BOYUT = 9;
    public static final int MAX_HATA = 3; 

    private Hucre[][] tahta;
    private int[][] cozum;
    private Stack<Komut> hamleGecmisi;
    private int hamleSayisi;
    private int hataSayisi;

    private OyunYoneticisi() {
        hamleGecmisi = new Stack<>();
        yeniOyun("Kolay");
    }

    public static OyunYoneticisi getInstance() {
        if (instance == null) {
            instance = new OyunYoneticisi();
        }
        return instance;
    }

    public void yeniOyun(String zorluk) {
        this.tahta = TahtaFactory.tahtaOlustur(zorluk);
        this.cozum = TahtaFactory.cozumOlustur(zorluk);
        this.hamleGecmisi.clear();
        this.hamleSayisi = 0;
        this.hataSayisi = 0;
    }

    public Hucre[][] getTahta() {
        return tahta;
    }

    public int getHataSayisi() {
        return hataSayisi;
    }

    public boolean kaybettiMi() {
        return hataSayisi >= MAX_HATA;
    }

    
    public boolean hamleYap(int satir, int sutun, int deger) {
        Hucre hucre = tahta[satir][sutun];
        if (!hucre.duzenlenebilirMi()) {
            return false;
        }

        if (deger == cozum[satir][sutun]) {
            hucre.degerAta(deger);
            if (hucre instanceof DuzenlenebilirHucre) {
                ((DuzenlenebilirHucre) hucre).kilitle();
            }
            hamleSayisi++;
            return true;
        } else {
            Komut komut = new HamleKomutu(hucre, deger);
            komut.calistir();
            hamleGecmisi.push(komut);
            hamleSayisi++;
            if (deger != 0) { 
                hataSayisi++;
            }
            return true;
        }
    }

   
    public boolean hamleYap(int satir, int sutun) {
        return hamleYap(satir, sutun, 0);
    }

    
    public boolean geriAl() {
        if (!hamleGecmisi.isEmpty()) {
            Komut sonKomut = hamleGecmisi.pop();
            sonKomut.geriAl();
            return true;
        }
        return false;
    }

    public boolean dogruMu(int satir, int sutun) {
        return tahta[satir][sutun].getDeger() == cozum[satir][sutun];
    }

    public boolean oyunBittiMi() {
        for (int i = 0; i < BOYUT; i++) {
            for (int j = 0; j < BOYUT; j++) {
                if (tahta[i][j].getDeger() != cozum[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "Hamle: " + hamleSayisi + " | Hata: " + hataSayisi + "/" + MAX_HATA;
    }
}