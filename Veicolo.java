public class Veicolo
{
    private String modello, targa, alimentazione;
    private int numeroPosti;
    private double prezzo;

    public Veicolo(String modello, String targa, String alimentazione, int numeroPosti, double prezzo)
    {
        this.modello = modello;
        this.targa = targa;
        this.alimentazione = alimentazione;
        this.numeroPosti = numeroPosti;
        this.prezzo = prezzo;
    }

    public Veicolo()
    {
        modello = "Agera RS";
        targa = "NE203RO";
        alimentazione = "benzina";
        numeroPosti = 2;
        prezzo = 2100000;
    }

    public String getModello(){return modello;}
    public String getTarga(){return targa;}
    public String getAlimentazione(){return alimentazione;}
    public int getNumeroPosti(){return numeroPosti;}
    public double getPrezzo(){return prezzo;}

    public void setModello(String modello){this.modello = modello;}
    public void setTarga(String targa){this.targa = targa;}
    public void setAlimentazione(String alimentazione){this.alimentazione = alimentazione;}
    public void setNumeroPosti(int numeroPosti){this.numeroPosti = numeroPosti;}
    public void setPrezzo(double prezzo){this.prezzo = prezzo;}


    public boolean aumentaPrezzo()
    {
        boolean modificato = false;

        if(alimentazione.equals("diesel"))
        {
            prezzo += 500;
            modificato = true;
        }

        return modificato;
    }

    public double prezzoScontato(double sconto)
    {
        double prezzoScontato = prezzo - (prezzo * sconto) / 100;
        return prezzoScontato;
    }
}
