package com.mycompany.semd_yevheniiodai.app;
import com.mycompany.semd_yevheniiodai.structures.*;
import com.mycompany.semd_yevheniiodai.model.*;
import java.nio.file.*;
import java.io.*;
import java.util.*;
public class GrafIO {
    public static AbstGraf<String,Mesto,Komunikace> nacti(Path path) throws IOException {
        var g=new AbstGraf<String,Mesto,Komunikace>();
        List<String[]> hrany=new ArrayList<>();
        int cislo=0;
        for(String line:Files.readAllLines(path)) {
            cislo++; if(line.isBlank()||line.startsWith("#")) continue;
            String[] p=line.split(";",-1);
            try {
                if(p.length==3 && p[0].equals("M")) g.vlozVrchol(p[1],new Mesto(p[1],Integer.parseInt(p[2])));
                else if(p.length==5 && p[0].equals("K")) hrany.add(p);
                else throw new IllegalArgumentException("Neplatný formát");
            } catch(RuntimeException e) { throw new IOException("Řádek "+cislo+": "+e.getMessage(),e); }
        }
        for(String[] p:hrany) g.vlozHranu(p[1],p[2],new Komunikace(Integer.parseInt(p[3]),p[4]));
        return g;
    }
    public static void uloz(Path path,AbstGraf<String,Mesto,Komunikace> g) throws IOException {
        List<String> lines=new ArrayList<>();
        for(Mesto m:g.seznamVrcholu()) lines.add("M;"+m.nazev()+";"+m.pocetObyvatel());
        for(var h:g.seznamHran()) lines.add("K;"+h.od()+";"+h.doKam()+";"+h.data().cislo()+";"+h.data().trida());
        Files.write(path,lines);
    }
}
