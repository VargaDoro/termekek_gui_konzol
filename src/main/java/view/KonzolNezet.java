package view;

import model.TermekekMuveletek;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class KonzolNezet {
    private TermekekMuveletek muveletek;

    public KonzolNezet() {
        muveletek = new TermekekMuveletek();
        System.out.println("legdrágább termék: " + muveletek.legdragabb());

        System.out.print("termékéek abc sorrendben: ");
        String s = "";
        TreeSet<String> ts = new TreeSet<>((Collection) muveletek.termekNevek());
        for (String termek : ts){
            s += termek + "; ";
        }
        System.out.println(s.substring(0,s.length()-2));

        System.out.println("átlag termékenként abc-ben: ");
        TreeMap<String, Double> tm = new TreeMap<>(muveletek.atlagArak());
        for (Map.Entry<String, Double> entry : tm.entrySet()) {
            System.out.println("%s: %".formatted(entry.getKey(), entry.getValue()));
        }
    }
}
