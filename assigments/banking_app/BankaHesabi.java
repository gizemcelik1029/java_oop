public class BankaHesabi {
    private String hesapSahibi;
    private String hesapNo;
    private double bakiye;

    public BankaHesabi() {
        this.hesapSahibi = "Bilinmiyor";
        this.hesapNo = "0000";
        this.bakiye = 0.0;
    }

    public BankaHesabi(String hesapSahibi, String hesapNo) {
        this.hesapSahibi = hesapSahibi;
        this.hesapNo = hesapNo;
        this.bakiye = 0.0;
    }
 
    public BankaHesabi(String hesapSahibi, String hesapNo, double baslangicBakiyesi) {
        this.hesapSahibi = hesapSahibi;
        this.hesapNo = hesapNo;
        if (baslangicBakiyesi >= 0) {
            this.bakiye = baslangicBakiyesi;
        } else {
            System.out.println("Hata: Başlangıç bakiyesi negatif olamaz, bakiye 0 TL olarak ayarlandı.");
            this.bakiye = 0.0;
        }
    }

    public void paraYatir(double tutar) {
        if (tutar > 0) {
            this.bakiye += tutar;
            System.out.println(this.hesapSahibi + " hesabına " + tutar + " TL yatırıldı. Güncel Bakiye: " + this.bakiye + " TL");
        } else {
            System.out.println("Hata: Yatırılacak tutar sıfırdan büyük olmalıdır!");
        }
    }

    public boolean paraCek(double tutar) {
        if (tutar <= 0) {
            System.out.println("Hata: Çekilecek tutar sıfırdan büyük olmalıdır!");
            return false;
        }
        if (tutar <= this.bakiye) {
            this.bakiye -= tutar;
            System.out.println(this.hesapSahibi + " hesabından " + tutar + " TL çekildi. Kalan Bakiye: " + this.bakiye + " TL");
            return true;
        } else {
            System.out.println("İşlem Başarısız: Yetersiz bakiye! Mevcut Bakiye: " + this.bakiye + " TL, Çekilmek İstenen: " + tutar + " TL");
            return false;
        }
    }

    public boolean havaleEftYap(BankaHesabi hedefHesap, double tutar) {
        if (hedefHesap == null) {
            System.out.println("Hata: Geçersiz hedef hesap!");
            return false;
        }
        System.out.println( this.hesapSahibi + " -> " + hedefHesap.getHesapSahibi() + " (" + hedefHesap.getHesapNo() + ") Havale/EFT Başlatılıyor...");

        boolean basarili = this.paraCek(tutar);
        if (basarili) {
            hedefHesap.paraYatir(tutar);
            System.out.println("Havale/EFT işlemi başarıyla tamamlandı.\n");
            return true;
        } else {
            System.out.println("Bakiye yetersiz olduğundan Havale/EFT gerçekleştirilemedi!\n");
            return false;
        }
    }

    public String getHesapSahibi() {
        return hesapSahibi;
    }

    public void setHesapSahibi(String hesapSahibi) {
        this.hesapSahibi = hesapSahibi;
    }

    public String getHesapNo() {
        return hesapNo;
    }

    public void setHesapNo(String hesapNo) {
        this.hesapNo = hesapNo;
    }

    public double getBakiye() {
        return bakiye;
    }

    public void setBakiye(double bakiye) {
        if (bakiye >= 0) {
            this.bakiye = bakiye;
        } else {
            System.out.println("Hata: Bakiye negatif bir değere eşitlenemez!");
        }
    }

    public void hesapBilgisiYazdir() {
        System.out.println("-----------------------------------------");
        System.out.println("Hesap No      : " + this.hesapNo);
        System.out.println("Hesap Sahibi  : " + this.hesapSahibi);
        System.out.println("Mevcut Bakiye : " + this.bakiye + " TL");
        System.out.println("-----------------------------------------");
    }
}