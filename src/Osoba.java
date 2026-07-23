public class Osoba {
    private String imePrezime;
    private String oib;
    private Zadatak[] dodijeljeniZadaci;
    private int brojRadnihSati;

    public Osoba(String imePrezime, String oib, Zadatak[] dodijeljeniZadaci) {
        this.imePrezime = imePrezime;
        this.oib = oib;
        this.dodijeljeniZadaci = dodijeljeniZadaci;
        this.brojRadnihSati = 0;   // ❌ "brojRadnihSati" NIJE parametar konstruktora!
    }

    public void radi(Zadatak zadatak, int sati) {
        boolean pronadjen = false;

        for (int i = 0; i < dodijeljeniZadaci.length; i++) {
            if (dodijeljeniZadaci[i] == zadatak) {
                pronadjen = true;
            }
        }

        if (!pronadjen) {
            System.out.println("Osobi nije dodijeljen zadatak");
            return;
        }

        if (zadatak.getPreostaliSati() < sati) {
            System.out.println("Nema dovoljno sati na zadatku");
            return;
        }

        zadatak.setPreostaliSati(zadatak.getPreostaliSati() - sati);
        brojRadnihSati = brojRadnihSati + sati;
        System.out.println(imePrezime + " je odradio/la " + sati + "h na zadatku " + zadatak.getNaziv());
    }
}