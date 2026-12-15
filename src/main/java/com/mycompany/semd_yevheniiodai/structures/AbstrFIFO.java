package com.mycompany.semd_yevheniiodai.structures;
import com.mycompany.semd_yevheniiodai.abstrdoublelist.AbstrDoubleList;
public class AbstrFIFO<T> {
 private final AbstrDoubleList<T> list = new AbstrDoubleList<>();
 public void zrus() { list.zrus(); }
 public boolean jePrazdny() { return list.jePrazdny(); }
 public void vloz(T data) { list.vlozPosledni(data); }
 public T odeber() { return list.odeberPrvni(); }
}
