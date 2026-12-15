package com.mycompany.semd_yevheniiodai.app;
import com.mycompany.semd_yevheniiodai.structures.*;
import com.mycompany.semd_yevheniiodai.model.*;
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

public class ProgGraf extends JFrame {
    private AbstGraf<String,Mesto,Komunikace> graf=new AbstGraf<>();
    private final JTextArea vystup=new JTextArea(22,80);
    @FunctionalInterface private interface Akce { String proved() throws Exception; }
    public ProgGraf() {
        super("Semestrální práce D – Silniční síť");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel menu=new JPanel(); menu.setLayout(new BoxLayout(menu,BoxLayout.Y_AXIS));
        JPanel mesta=radek(menu,"Města");
        tlacitko(mesta,"Vlož vrchol",()->{String n=vstup("Název města"); graf.vlozVrchol(n,new Mesto(n,cele("Počet obyvatel"))); return vypis();});
        tlacitko(mesta,"Najdi vrchol",()->nalezen(graf.najdiVrchol(vstup("Název města"))));
        tlacitko(mesta,"Odeber vrchol",()->nalezen(graf.odeberVrchol(vstup("Název města"))));
        JPanel silnice=radek(menu,"Komunikace");
        tlacitko(silnice,"Vlož hranu",()->{String a=vstup("První město"), b=vstup("Druhé město"); graf.vlozHranu(a,b,new Komunikace(cele("Číslo komunikace"),vstup("Třída komunikace"))); return vypis();});
        tlacitko(silnice,"Najdi hranu",()->nalezen(graf.najdiHranu(vstup("První město"),vstup("Druhé město"))));
        tlacitko(silnice,"Odeber hranu",()->nalezen(graf.odeberHranu(vstup("První město"),vstup("Druhé město"))));
        JPanel pruchod=radek(menu,"Prohlídka a tabulky");
        tlacitko(pruchod,"Do šířky (BFS)",()->prohlidka(eTypProhl.DO_SIRKY));
        tlacitko(pruchod,"Do hloubky (DFS)",()->prohlidka(eTypProhl.DO_HLOUBKY));
        tlacitko(pruchod,"Setřiď sousedy",()->{graf.setridSousedy();return "Tabulky sousedů seřazeny. Najdi nyní používá binární vyhledávání.\n"+vypis();});
        tlacitko(pruchod,"Vyvaž BVS",()->{graf.vyvazBVS();return vypis();});
        JPanel soubor=radek(menu,"Soubor");
        tlacitko(soubor,"Import CSV",()->{graf=GrafIO.nacti(vyber(false));return vypis();});
        tlacitko(soubor,"Export CSV",()->{GrafIO.uloz(vyber(true),graf);return "Graf uložen.";});
        tlacitko(soubor,"Ulož výstup",()->{Files.writeString(vyber(true),vystup.getText());return vystup.getText();});
        tlacitko(soubor,"Ukázkový graf",()->{graf=GrafIO.nacti(Path.of("graf.csv"));return vypis();});
        tlacitko(soubor,"Zobraz graf",this::vypis);
        vystup.setEditable(false); vystup.setFont(new Font(Font.MONOSPACED,Font.PLAIN,14));
        add(menu,BorderLayout.NORTH);add(new JScrollPane(vystup),BorderLayout.CENTER);
        pack();setLocationRelativeTo(null);
    }
    private JPanel radek(JPanel menu,String title) { JPanel p=new JPanel(new FlowLayout(FlowLayout.LEFT));p.setBorder(BorderFactory.createTitledBorder(title));menu.add(p);return p; }
    private void tlacitko(JPanel p,String name,Akce a) { JButton b=new JButton(name);p.add(b);b.addActionListener(e->{try{vystup.setText(a.proved());}catch(CancellationException ignored){}catch(Exception ex){vystup.setText("Chyba: "+ex.getMessage());}}); }
    private String vstup(String msg) {String s=JOptionPane.showInputDialog(this,msg);if(s==null)throw new CancellationException();return s.trim();}
    private int cele(String msg) {return Integer.parseInt(vstup(msg));}
    private String nalezen(Object o) {return o==null?"Nenalezeno":o.toString();}
    private Path vyber(boolean save) {JFileChooser f=new JFileChooser(".");int r=save?f.showSaveDialog(this):f.showOpenDialog(this);if(r!=JFileChooser.APPROVE_OPTION)throw new CancellationException();return f.getSelectedFile().toPath();}
    private String prohlidka(eTypProhl typ) {
        Iterator<Mesto> it=graf.vrcholovaProhlidka(vstup("Počáteční město"),typ);
        StringBuilder s=new StringBuilder(typ+"\n");while(it.hasNext())s.append(it.next()).append('\n');return s.toString();
    }
    private String vypis() {StringBuilder s=new StringBuilder("MĚSTA\n");for(Mesto m:graf.seznamVrcholu())s.append(m).append('\n');s.append("\nKOMUNIKACE\n");for(var h:graf.seznamHran())s.append(h.od()).append(" <-> ").append(h.doKam()).append(": ").append(h.data()).append('\n');return s.toString();}
    public static void main(String[] args) { SwingUtilities.invokeLater(()->new ProgGraf().setVisible(true)); }
}
