package model;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;

public class TermekekMuveletek {

    private TermekTarolo tarolo;
    
    public double legdragabb() {
        double max = 0;
        for (TermekModel t : tarolo.getLista()){
            if (t.getAr() > max){
                max = t.getAr();
            }
        }
        return max;
    }

    public TermekTarolo termekNevek() {
        return tarolo;
    }

    public Map<String, Double> atlagArak() {
        Map<String, Double> osszes = new TreeMap<>();
        Map<String, Integer> db = new TreeMap<>();
        
        for (TermekModel t : tarolo.getLista()){
            String kod = t.getKod();
            
            osszes.put(kod, osszes.getOrDefault(kod, 0.0) + t.getAr());
            db.put(kod, db.getOrDefault(kod, 0) + 1);
        }
        Map<String, Double> atlag = new TreeMap<>();
        
        for (String kod : osszes.keySet()){
            atlag.put(kod, osszes.get(kod) / db.get(kod));
        }
        return atlag;
    }
    
}
