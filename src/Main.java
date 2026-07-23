public class Main {
    public static void main(String[] args) {
        Zadatak zadatak1 = new Zadatak("Analiza potreba", 10);
        Zadatak zadatak2 = new Zadatak("Analiza dionika", 10);

        Zadatak[] zadaciOsobe = { zadatak1, zadatak2 };

        Osoba osoba = new Osoba("Enver Raković", "123456789", zadaciOsobe);

        osoba.radi(zadatak1, 3);

        osoba.radi(zadatak2, 100);        // namjerno traži VIŠE sati nego zadatak2 ima

        Zadatak tudiZadatak = new Zadatak("Nepovezan zadatak", 20);
        osoba.radi(tudiZadatak, 2);        // namjerno zadatak koji OSOBI nije dodijeljen
    }
}