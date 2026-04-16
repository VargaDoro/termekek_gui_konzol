package model;

public class TermekModel {
    private String kod;
    private double ar;

    public TermekModel(String kod, double ar) {
        this.kod = kod;
        this.ar = ar;
    }

    public TermekModel(String sor) {
        String[] adatok = sor.split(";");
        this.kod = adatok[0].trim();
        this.ar = Double.parseDouble(adatok[1].trim());

    }

    public String getKod() {
        return kod;
    }

    public double getAr() {
        return ar;
    }

    @Override
    public String toString() {
        return "TermekModel{" +
                "kod='" + kod + '\'' +
                ", ar=" + ar +
                '}';
    }
}
