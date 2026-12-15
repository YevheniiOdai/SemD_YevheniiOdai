import com.mycompany.semd_yevheniiodai.structures.*;
import com.mycompany.semd_yevheniiodai.app.GrafIO;
import java.util.*;
import java.nio.file.*;
public class SmokeTest {
 static void ok(boolean b) {if(!b)throw new AssertionError();}
 static void rejects(Runnable r) {try{r.run();throw new AssertionError("Expected exception");}catch(IllegalArgumentException|NoSuchElementException e){}}
 static <T> List<T> list(Iterator<T> it) {List<T> a=new ArrayList<>();it.forEachRemaining(a::add);return a;}
 public static void main(String[] args) throws Exception {
 var t=new AbstrTablePole<Integer,String>();t.vloz(3,"C");t.vloz(1,"A");t.vloz(2,"B");ok(!t.jeSetridena());ok(t.najdi(1).equals("A"));t.setrid();ok(t.jeSetridena());ok(t.najdi(3).equals("C"));ok(t.najdi(4)==null);ok(t.odeber(2).equals("B"));rejects(()->t.vloz(1,"X"));t.vloz(0,"Z");ok(!t.jeSetridena());
 var g=new AbstGraf<String,String,Integer>();for(String s:List.of("A","B","C","D","E"))g.vlozVrchol(s,s);
 g.vlozHranu("A","B",1);g.vlozHranu("A","C",2);g.vlozHranu("B","D",3);g.vlozHranu("C","D",4);g.vlozHranu("B","C",5);
 ok(g.najdiHranu("B","A")==1);ok(g.seznamHran().size()==5);rejects(()->g.vlozHranu("B","A",7));rejects(()->g.vlozHranu("A","A",8));rejects(()->g.vlozHranu("A","Z",8));rejects(()->g.vlozVrchol("A","A"));
 g.setridSousedy();g.vyvazBVS();ok(list(g.vrcholovaProhlidka("A",eTypProhl.DO_SIRKY)).equals(List.of("A","B","C","D")));ok(list(g.vrcholovaProhlidka("A",eTypProhl.DO_HLOUBKY)).equals(List.of("A","B","C","D")));ok(list(g.vrcholovaProhlidka("E",eTypProhl.DO_SIRKY)).equals(List.of("E")));
 ok(g.odeberHranu("B","A")==1);ok(g.najdiHranu("A","B")==null);ok(g.odeberVrchol("C").equals("C"));ok(g.najdiHranu("A","C")==null);ok(g.najdiHranu("D","C")==null);ok(g.seznamHran().size()==1);ok(g.odeberVrchol("Z")==null);
 var a=GrafIO.nacti(Path.of("graf.csv"));Path f=Files.createTempFile("graf",".csv");GrafIO.uloz(f,a);var b=GrafIO.nacti(f);ok(a.seznamVrcholu().equals(b.seznamVrcholu()));ok(a.seznamHran().equals(b.seznamHran()));Files.delete(f);
 System.out.println("SmokeTest: OK");
 }
}