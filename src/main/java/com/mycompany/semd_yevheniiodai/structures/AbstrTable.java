package com.mycompany.semd_yevheniiodai.structures;
import java.util.*;
public class AbstrTable<K extends Comparable<K>, V> {
 private class Node { K key; V value; Node left,right; Node(K k,V v){key=k;value=v;} }
 private Node root;
 public void zrus(){root=null;}
 public boolean jePrazdny(){return root==null;}
 public V najdi(K key){Node n=root; while(n!=null){int c=key.compareTo(n.key); if(c==0)return n.value; n=c<0?n.left:n.right;}return null;}
 public void vloz(K key,V value){Objects.requireNonNull(key);Objects.requireNonNull(value);root=insert(root,key,value);}
 private Node insert(Node n,K k,V v){if(n==null)return new Node(k,v);int c=k.compareTo(n.key);if(c==0)throw new IllegalArgumentException("Duplicitní ID");if(c<0)n.left=insert(n.left,k,v);else n.right=insert(n.right,k,v);return n;}
 public V odeber(K key){V v=najdi(key);if(v!=null)root=remove(root,key);return v;}
 private Node remove(Node n,K k){int c=k.compareTo(n.key);if(c<0)n.left=remove(n.left,k);else if(c>0)n.right=remove(n.right,k);else{if(n.left==null)return n.right;if(n.right==null)return n.left;Node s=n.right;while(s.left!=null)s=s.left;n.key=s.key;n.value=s.value;n.right=remove(n.right,s.key);}return n;}
 public List<V> najdiVRozsahu(K od,K doK){if(od.compareTo(doK)>0)throw new IllegalArgumentException("Neplatný rozsah");List<V> out=new ArrayList<>();range(root,od,doK,out);return out;}
 private void range(Node n,K a,K b,List<V> out){if(n==null)return;int lo=n.key.compareTo(a),hi=n.key.compareTo(b);if(lo>0)range(n.left,a,b,out);if(lo>=0&&hi<=0)out.add(n.value);if(hi<0)range(n.right,a,b,out);}
 public void vybuduj(){List<Node> nodes=new ArrayList<>();collect(root,nodes);root=build(nodes,0,nodes.size());}
 private void collect(Node n,List<Node> a){if(n==null)return;collect(n.left,a);a.add(n);collect(n.right,a);}
 private Node build(List<Node>a,int l,int r){if(l>=r)return null;int m=(l+r)/2;Node n=a.get(m);n.left=build(a,l,m);n.right=build(a,m+1,r);return n;}
 public Iterator<V> vytvorIterator(eTypProhl typ){
 if(typ==eTypProhl.DO_SIRKY)return new Iterator<>(){final AbstrFIFO<Node> q=new AbstrFIFO<>();{if(root!=null)q.vloz(root);}public boolean hasNext(){return !q.jePrazdny();}public V next(){if(!hasNext())throw new NoSuchElementException();Node n=q.odeber();if(n.left!=null)q.vloz(n.left);if(n.right!=null)q.vloz(n.right);return n.value;}};
 return new Iterator<>(){final AbstrLIFO<Node> s=new AbstrLIFO<>();{push(root);}private void push(Node n){while(n!=null){s.vloz(n);n=n.left;}}public boolean hasNext(){return !s.jePrazdny();}public V next(){if(!hasNext())throw new NoSuchElementException();Node n=s.odeber();push(n.right);return n.value;}};
 }
}
