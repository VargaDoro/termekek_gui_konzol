package model;

import java.util.ArrayList;
import java.util.List;

public class TermekTarolo {
    private List<TermekModel> lista = new ArrayList<>();

    public void add(TermekModel t){
        lista.add(t);
    }

    public List<TermekModel> getLista(){
        return lista;
    }
}
