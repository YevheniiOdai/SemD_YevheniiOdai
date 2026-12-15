package com.mycompany.semd_yevheniiodai.structures;
import java.util.Iterator;
public interface IGraf<K extends Comparable<K>,V,E> {
    void vlozVrchol(K key,V data);
    V najdiVrchol(K key);
    V odeberVrchol(K key);
    void vlozHranu(K a,K b,E data);
    E najdiHranu(K a,K b);
    E odeberHranu(K a,K b);
    Iterator<V> vrcholovaProhlidka(K start,eTypProhl typ);
}
