public class Main {
    public static void main(String[] args) {
        System.out.println("=== BANKA HESAP YÖNETİM SİSTEMİ BAŞLATILDI ===\n");

        BankaHesabi hesap1 = new BankaHesabi("Gizem Çelik", "TR0001", 1000.0);
        hesap1.hesapBilgisiYazdir();

        BankaHesabi hesap2 = new BankaHesabi("Erdem Karavana", "TR0002");
        hesap2.hesapBilgisiYazdir();

        System.out.println("\n--- İŞLEM 1: PARA YATIRMA VE ÇEKME ---");
        hesap1.paraYatir(500.0);
        hesap1.paraCek(200.0);

        System.out.println("\n--- İŞLEM 2: HAVALE / EFT İŞLEMİ ---");
        hesap1.havaleEftYap(hesap2, 400.0);

        System.out.println("--- İŞLEM 3: YETERSİZ BAKİYE DENETİMİ ---");
        hesap2.paraCek(1000.0);

        System.out.println("\n--- GÜNCEL SON DURUM RAPORU ---");
        hesap1.hesapBilgisiYazdir();
        hesap2.hesapBilgisiYazdir();
    }
}