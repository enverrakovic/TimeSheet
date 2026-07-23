public class Zadatak {
    private String naziv;
    private int preostaliSati;

    public Zadatak(String naziv, int preostaliSati) {
        this.naziv = naziv;
        this.preostaliSati = preostaliSati;
    }

    public String getNaziv() {
        return naziv;
    }

    public int getPreostaliSati() {
        return preostaliSati;
    }

    public void setPreostaliSati(int preostaliSati) {
        this.preostaliSati = preostaliSati;
    }
}