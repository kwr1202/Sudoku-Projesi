import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class SudokuArayuz extends JFrame {
    
    private static final Color ARKA_PLAN = new Color(250, 246, 247);      
    private static final Color ANA_RENK = new Color(115, 25, 48);         
    private static final Color SECILI_KUTU = new Color(230, 185, 198);      
    private static final Color GRUP_VURGU = new Color(245, 228, 233);     
    private static final Color SABIT_KUTU = new Color(238, 232, 234);    
    private static final Color YAZI_KOYU = new Color(45, 30, 35);

    private JButton[][] kutular = new JButton[9][9];
    private OyunYoneticisi yonetici;
    private JLabel hataEtiketi;
    private JComboBox<String> zorlukSecimi;

    private int seciliSatir = -1;
    private int seciliSutun = -1;

    public SudokuArayuz() {
        yonetici = OyunYoneticisi.getInstance();

        setTitle("Sudoku - Kevser Biçer 030425036");
        setSize(560, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ARKA_PLAN);
        setLayout(new BorderLayout(10, 10));

        
        JPanel ustKapsayici = new JPanel(new BorderLayout());
        ustKapsayici.setBackground(ARKA_PLAN);

        JPanel baslikPanel = new JPanel();
        baslikPanel.setBackground(ANA_RENK);
        baslikPanel.setBorder(new EmptyBorder(12, 10, 12, 10));
        JLabel baslik = new JLabel("S U D O K U");
        baslik.setFont(new Font("Segoe UI", Font.BOLD, 24));
        baslik.setForeground(Color.WHITE);
        baslikPanel.add(baslik);

      
        JPanel kontrolPanel = new JPanel(new BorderLayout());
        kontrolPanel.setBackground(ARKA_PLAN);
        kontrolPanel.setBorder(new EmptyBorder(10, 20, 8, 20));

        JPanel solKontrol = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        solKontrol.setBackground(ARKA_PLAN);

        JLabel zorlukLbl = new JLabel("Zorluk:");
        zorlukLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        zorlukLbl.setForeground(YAZI_KOYU);

        zorlukSecimi = new JComboBox<>(new String[]{"Kolay", "Orta", "Zor"});
        zorlukSecimi.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        zorlukSecimi.setBackground(Color.WHITE);

        JButton yeniOyunBtn = butonOlustur("Sıfırla", ANA_RENK, Color.WHITE);
        JButton geriAlBtn = butonOlustur("Geri Al", ANA_RENK, Color.WHITE);

        solKontrol.add(zorlukLbl);
        solKontrol.add(zorlukSecimi);
        solKontrol.add(yeniOyunBtn);
        solKontrol.add(geriAlBtn);

        hataEtiketi = new JLabel("Hata: 0/" + OyunYoneticisi.MAX_HATA);
        hataEtiketi.setFont(new Font("Segoe UI", Font.BOLD, 13));
        hataEtiketi.setForeground(ANA_RENK);
        hataEtiketi.setBackground(Color.WHITE);
        hataEtiketi.setOpaque(true);
        hataEtiketi.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ANA_RENK, 1, true),
                new EmptyBorder(4, 10, 4, 10)
        ));

        kontrolPanel.add(solKontrol, BorderLayout.WEST);
        kontrolPanel.add(hataEtiketi, BorderLayout.EAST);

        ustKapsayici.add(baslikPanel, BorderLayout.NORTH);
        ustKapsayici.add(kontrolPanel, BorderLayout.SOUTH);
        add(ustKapsayici, BorderLayout.NORTH);

        
        JPanel tahtaPanel = new JPanel(new GridLayout(9, 9));
        tahtaPanel.setBackground(ARKA_PLAN);
        tahtaPanel.setBorder(new EmptyBorder(0, 20, 0, 20));

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                JButton btn = new JButton();
                btn.setFont(new Font("Segoe UI", Font.BOLD, 21));
                btn.setFocusPainted(false);

                int ust = (i % 3 == 0) ? 3 : 1;
                int sol = (j % 3 == 0) ? 3 : 1;
                int alt = (i == 8) ? 3 : 1;
                int sag = (j == 8) ? 3 : 1;
                btn.setBorder(new MatteBorder(ust, sol, alt, sag, ANA_RENK));

                final int satir = i;
                final int sutun = j;
                btn.addActionListener(e -> hucreSec(satir, sutun));

                kutular[i][j] = btn;
                tahtaPanel.add(btn);
            }
        }
        add(tahtaPanel, BorderLayout.CENTER);


        JPanel sayiPaneli = new JPanel(new GridLayout(1, 10, 6, 6));
        sayiPaneli.setBackground(ARKA_PLAN);
        sayiPaneli.setBorder(new EmptyBorder(6, 20, 18, 20));
        sayiPaneli.setPreferredSize(new Dimension(0, 68));

        for (int s = 1; s <= 9; s++) {
            final int sayi = s;
            JButton sayiBtn = butonOlustur(String.valueOf(sayi), Color.WHITE, ANA_RENK);
            sayiBtn.setFont(new Font("Segoe UI", Font.BOLD, 17));
            sayiBtn.setBorder(new LineBorder(ANA_RENK, 1, true));
            sayiBtn.addActionListener(e -> sayiYerlestir(sayi));
            sayiPaneli.add(sayiBtn);
        }

        JButton silBtn = butonOlustur("Sil", ANA_RENK, Color.WHITE);
        silBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        silBtn.addActionListener(e -> hucreTemizle());
        sayiPaneli.add(silBtn);

        add(sayiPaneli, BorderLayout.SOUTH);

        // Olaylar
        zorlukSecimi.addActionListener(e -> yeniOyunBaslat());
        yeniOyunBtn.addActionListener(e -> yeniOyunBaslat());

        geriAlBtn.addActionListener(e -> {
            if (yonetici.geriAl()) {
                ekraniGuncelle();
            }
        });

        ekraniGuncelle();
    }

    private JButton butonOlustur(String metin, Color arkaPlan, Color yaziRengi) {
        JButton btn = new JButton(metin);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(arkaPlan);
        btn.setForeground(yaziRengi);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void yeniOyunBaslat() {
        String secilen = (String) zorlukSecimi.getSelectedItem();
        yonetici.yeniOyun(secilen);
        seciliSatir = -1;
        seciliSutun = -1;
        ekraniGuncelle();
    }

    private void hucreSec(int satir, int sutun) {
        seciliSatir = satir;
        seciliSutun = sutun;
        ekraniGuncelle();
    }

    private void sayiYerlestir(int sayi) {
        if (seciliSatir == -1 || seciliSutun == -1) return;
        if (!yonetici.getTahta()[seciliSatir][seciliSutun].duzenlenebilirMi()) return;

        yonetici.hamleYap(seciliSatir, seciliSutun, sayi);
        ekraniGuncelle();

        if (yonetici.dogruMu(seciliSatir, seciliSutun)) {
            if (yonetici.oyunBittiMi()) {
                JOptionPane.showMessageDialog(this, "Tebrikler! Sudoku'yu tamamladınız!\n" + yonetici);
                yeniOyunBaslat();
            }
        } else if (yonetici.kaybettiMi()) {
            JOptionPane.showMessageDialog(this, "3 hata yaptınız, oyunu kaybettiniz!\nYeni oyun başlatılıyor.");
            yeniOyunBaslat();
        }
    }

    private void hucreTemizle() {
        if (seciliSatir == -1 || seciliSutun == -1) return;
        yonetici.hamleYap(seciliSatir, seciliSutun);
        ekraniGuncelle();
    }

    private void ekraniGuncelle() {
        hataEtiketi.setText("Hata: " + yonetici.getHataSayisi() + "/" + OyunYoneticisi.MAX_HATA);
        Hucre[][] tahta = yonetici.getTahta();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                Hucre h = tahta[i][j];
                kutular[i][j].setText(h.toString());

                boolean ayniGrup = (seciliSatir != -1) &&
                        (i == seciliSatir || j == seciliSutun ||
                        (i / 3 == seciliSatir / 3 && j / 3 == seciliSutun / 3));

                if (i == seciliSatir && j == seciliSutun) {
                    kutular[i][j].setBackground(SECILI_KUTU);
                } else if (ayniGrup) {
                    kutular[i][j].setBackground(GRUP_VURGU);
                } else if (!h.duzenlenebilirMi()) {
                    kutular[i][j].setBackground(SABIT_KUTU);
                } else {
                    kutular[i][j].setBackground(Color.WHITE);
                }

                if (h.duzenlenebilirMi() && h.getDeger() != 0 && !yonetici.dogruMu(i, j)) {
                    kutular[i][j].setForeground(new Color(200, 20, 40));
                } else {
                    kutular[i][j].setForeground(YAZI_KOYU);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SudokuArayuz().setVisible(true);
        });
    }
}