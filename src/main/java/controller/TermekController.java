package controller;

import model.TermekModel;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TermekController {

    public void fileBeolvas(){
        try {
            List<String> adatok = Files.readAllLines(Path.of("termekek.txt"));
            List<TermekModel> termekek = new ArrayList<>();
            for (int i = 0; i < adatok.size(); i++) {
                termekek.add(new TermekModel(adatok.get(i)));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    
}
