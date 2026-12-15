package com.mycompany.semd_yevheniiodai.structures;
import java.util.*;

/** Hvězda: BVS vrcholů, u každého vrcholu tabulka sousedů nad polem. */
public class AbstGraf<K extends Comparable<K>,V,E> implements IGraf<K,V,E> {
    private class Vrchol {
        final K key; final V data;
        final AbstrTablePole<K,Hrana> sousede=new AbstrTablePole<>();
        Vrchol(K key,V data) { this.key=key; this.data=data; }
    }
    private class Hrana {
        final Vrchol a,b; final E data;
        Hrana(Vrchol a,Vrchol b,E data) { this.a=a;this.b=b;this.data=data; }
        Vrchol druhy(Vrchol v) { return v==a?b:a; }
    }
    public record Spoj<K,E>(K od,K doKam,E data) {}
    private final AbstrTable<K,Vrchol> vrcholy=new AbstrTable<>();
    public void vlozVrchol(K key,V data) { vrcholy.vloz(key,new Vrchol(Objects.requireNonNull(key),Objects.requireNonNull(data))); }
    public V najdiVrchol(K key) { Vrchol v=vrcholy.najdi(key); return v==null?null:v.data; }
    private Vrchol vyzaduj(K key) { Vrchol v=vrcholy.najdi(key); if(v==null) throw new NoSuchElementException("Neznámý vrchol: "+key); return v; }
    public void vlozHranu(K a,K b,E data) {
        Vrchol x=vyzaduj(a), y=vyzaduj(b);
        if(x==y) throw new IllegalArgumentException("Smyčka není povolena");
        if(x.sousede.najdi(b)!=null) throw new IllegalArgumentException("Násobná hrana není povolena");
        Hrana h=new Hrana(x,y,Objects.requireNonNull(data));
        x.sousede.vloz(b,h); y.sousede.vloz(a,h);
    }
    public E najdiHranu(K a,K b) {
        Vrchol x=vrcholy.najdi(a); if(x==null) return null;
        Hrana h=x.sousede.najdi(b); return h==null?null:h.data;
    }
    public E odeberHranu(K a,K b) {
        Vrchol x=vrcholy.najdi(a); if(x==null) return null;
        Hrana h=x.sousede.odeber(b); if(h==null) return null;
        h.druhy(x).sousede.odeber(a); return h.data;
    }
    public V odeberVrchol(K key) {
        Vrchol v=vrcholy.najdi(key); if(v==null) return null;
        for(Hrana h:v.sousede) h.druhy(v).sousede.odeber(key);
        v.sousede.zrus(); vrcholy.odeber(key); return v.data;
    }
    public void setridSousedy() {
        Iterator<Vrchol> it=vrcholy.vytvorIterator(eTypProhl.DO_HLOUBKY);
        while(it.hasNext()) it.next().sousede.setrid();
    }
    public void vyvazBVS() { vrcholy.vybuduj(); }
    public List<V> seznamVrcholu() {
        List<V> out=new ArrayList<>(); Iterator<Vrchol> it=vrcholy.vytvorIterator(eTypProhl.DO_HLOUBKY);
        while(it.hasNext()) out.add(it.next().data); return out;
    }
    public List<Spoj<K,E>> seznamHran() {
        List<Spoj<K,E>> out=new ArrayList<>(); Iterator<Vrchol> it=vrcholy.vytvorIterator(eTypProhl.DO_HLOUBKY);
        while(it.hasNext()) { Vrchol v=it.next(); for(Hrana h:v.sousede) if(h.a==v) out.add(new Spoj<>(h.a.key,h.b.key,h.data)); }
        return out;
    }
    /** Prohlídka komponenty dosažitelné ze startu. */
    public Iterator<V> vrcholovaProhlidka(K start,eTypProhl typ) {
        Vrchol prvni=vyzaduj(start); Objects.requireNonNull(typ);
        if(typ==eTypProhl.DO_SIRKY) return new Iterator<>() {
            private final Set<Vrchol> navstivene=new HashSet<>();
            private final AbstrFIFO<Vrchol> fronta=new AbstrFIFO<>();
            { navstivene.add(prvni); fronta.vloz(prvni); }
            public boolean hasNext() { return !fronta.jePrazdny(); }
            public V next() {
                if(!hasNext()) throw new NoSuchElementException();
                Vrchol v=fronta.odeber();
                for(Hrana h:v.sousede) { Vrchol u=h.druhy(v); if(navstivene.add(u)) fronta.vloz(u); }
                return v.data;
            }
        };
        return new Iterator<>() {
            private final Set<Vrchol> navstivene=new HashSet<>();
            private final AbstrLIFO<Vrchol> zasobnik=new AbstrLIFO<>();
            private Vrchol dalsi;
            { zasobnik.vloz(prvni); posun(); }
            private void posun() {
                dalsi=null;
                while(!zasobnik.jePrazdny()) {
                    Vrchol v=zasobnik.odeber();
                    if(navstivene.add(v)) { dalsi=v; return; }
                }
            }
            public boolean hasNext() { return dalsi!=null; }
            public V next() {
                if(!hasNext()) throw new NoSuchElementException();
                Vrchol v=dalsi;
                List<Vrchol> sousede=new ArrayList<>();
                for(Hrana h:v.sousede) if(!navstivene.contains(h.druhy(v))) sousede.add(h.druhy(v));
                for(int i=sousede.size()-1;i>=0;i--) zasobnik.vloz(sousede.get(i));
                posun(); return v.data;
            }
        };
    }
}
