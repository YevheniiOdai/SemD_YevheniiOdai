package com.mycompany.semd_yevheniiodai.structures;
import java.util.*;

/** Tabulka nad dynamickým polem, bez použití hotové mapy. */
public class AbstrTablePole<K extends Comparable<K>, V> implements Iterable<V> {
    private static class Prvek<K,V> {
        final K key; final V value;
        Prvek(K key,V value) { this.key=key; this.value=value; }
    }
    private final ArrayList<Prvek<K,V>> pole = new ArrayList<>();
    private boolean setridena = true;
    public boolean jeSetridena() { return setridena; }
    public boolean jePrazdny() { return pole.isEmpty(); }
    public int velikost() { return pole.size(); }
    public void zrus() { pole.clear(); setridena=true; }
    private int index(K key) {
        Objects.requireNonNull(key);
        if (!setridena) {
            for(int i=0;i<pole.size();i++)
                if(key.compareTo(pole.get(i).key)==0) return i;
        } else {
            int l=0,r=pole.size()-1;
            while(l<=r) {
                int m=l+(r-l)/2;
                int c=key.compareTo(pole.get(m).key);
                if(c==0) return m;
                if(c<0) r=m-1; else l=m+1;
            }
        }
        return -1;
    }
    public V najdi(K key) { int i=index(key); return i<0?null:pole.get(i).value; }
    public void vloz(K key,V value) {
        Objects.requireNonNull(value);
        if(index(key)>=0) throw new IllegalArgumentException("Duplicitní klíč: "+key);
        if(!pole.isEmpty() && pole.get(pole.size()-1).key.compareTo(key)>0) setridena=false;
        pole.add(new Prvek<>(key,value));
    }
    public V odeber(K key) {
        int i=index(key); if(i<0) return null;
        V v=pole.remove(i).value;
        if(pole.size()<2) setridena=true;
        return v;
    }
    public void setrid() { pole.sort((a,b)->a.key.compareTo(b.key)); setridena=true; }
    public Iterator<V> iterator() {
        Iterator<Prvek<K,V>> it=pole.iterator();
        return new Iterator<>() {
            public boolean hasNext() { return it.hasNext(); }
            public V next() { return it.next().value; }
        };
    }
}
