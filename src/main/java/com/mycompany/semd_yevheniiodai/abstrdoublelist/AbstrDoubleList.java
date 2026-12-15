
package com.mycompany.semd_yevheniiodai.abstrdoublelist;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class AbstrDoubleList<T> implements IAbstrDoubleList<T> {

    private class Node {
        T data;
        Node next;
        Node prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node first;
    private Node last;
    private Node actual;

    @Override
    public void zrus() {
        first = null;
        last = null;
        actual = null;
    }

    @Override
    public boolean jePrazdny() {
        return first == null;
    }

    @Override
    public void vlozPrvni(T data) {
        Node newNode = new Node(data);
        if (jePrazdny()) {
            first = last = newNode;
        } else {
            newNode.next = first;
            first.prev = newNode;
            first = newNode;
        }
    }

    @Override
    public void vlozPosledni(T data) {
        Node newNode = new Node(data);
        if (jePrazdny()) {
            first = last = newNode;
        } else {
            newNode.prev = last;
            last.next = newNode;
            last = newNode;
        }
    }

    @Override
    public void vlozNaslednika(T data) {
        if (actual == null) {
            throw new NoSuchElementException("Aktuální prvek není nastaven.");
        }
        if (actual == last) {
            vlozPosledni(data);
            return;
        }
        Node newNode = new Node(data);
        newNode.next = actual.next;
        newNode.prev = actual;
        actual.next.prev = newNode;
        actual.next = newNode;
    }

    @Override
    public void vlozPredchudce(T data) {
        if (actual == null) {
            throw new NoSuchElementException("Aktuální prvek není nastaven.");
        }
        if (actual == first) {
            vlozPrvni(data);
            return;
        }
        Node newNode = new Node(data);
        newNode.prev = actual.prev;
        newNode.next = actual;
        actual.prev.next = newNode;
        actual.prev = newNode;
    }

    @Override
    public T zpristupniAktualni() {
        if (actual == null) {
            throw new NoSuchElementException("Aktuální prvek není nastaven.");
        }
        return actual.data;
    }

    @Override
    public T zpristupniPrvni() {
        if (jePrazdny()) {
            throw new NoSuchElementException("Seznam je prázdný.");
        }
        actual = first;
        return actual.data;
    }

    @Override
    public T zpristupniPosledni() {
        if (jePrazdny()) {
            throw new NoSuchElementException("Seznam je prázdný.");
        }
        actual = last;
        return actual.data;
    }

    @Override
    public T zpristupniNaslednika() {
        if (actual == null || actual.next == null) {
            throw new NoSuchElementException("Následník neexistuje.");
        }
        actual = actual.next;
        return actual.data;
    }

    @Override
    public T zpristupniPredchudce() {
        if (actual == null || actual.prev == null) {
            throw new NoSuchElementException("Předchůdce neexistuje.");
        }
        actual = actual.prev;
        return actual.data;
    }

    @Override
    public T odeberAktualni() {
        if (actual == null) {
            throw new NoSuchElementException("Aktuální prvek není nastaven.");
        }
        T data = actual.data;
        if (actual == first) {
            odeberPrvni();
        } else if (actual == last) {
            odeberPosledni();
        } else {
            actual.prev.next = actual.next;
            actual.next.prev = actual.prev;
            actual = first;
        }
        return data;
    }

    @Override
    public T odeberPrvni() {
        if (jePrazdny()) {
            throw new NoSuchElementException("Seznam je prázdný.");
        }
        T data = first.data;
        if (first == last) {
            first = last = actual = null;
        } else {
            if (actual == first) {
                actual = first.next;
            }
            first = first.next;
            first.prev = null;
        }
        return data;
    }

    @Override
    public T odeberPosledni() {
        if (jePrazdny()) {
            throw new NoSuchElementException("Seznam je prázdný.");
        }
        T data = last.data;
        if (first == last) {
            first = last = actual = null;
        } else {
            if (actual == last) {
                actual = first;
            }
            last = last.prev;
            last.next = null;
        }
        return data;
    }

    @Override
    public T odeberNaslednika() {
        if (actual == null || actual.next == null) {
            throw new NoSuchElementException("Následník neexistuje.");
        }
        Node toRemove = actual.next;
        T data = toRemove.data;
        if (toRemove == last) {
            last = actual;
            last.next = null;
        } else {
            actual.next = toRemove.next;
            toRemove.next.prev = actual;
        }
        return data;
    }

    @Override
    public T odeberPredchudce() {
        if (actual == null || actual.prev == null) {
            throw new NoSuchElementException("Předchůdce neexistuje.");
        }
        Node toRemove = actual.prev;
        T data = toRemove.data;
        if (toRemove == first) {
            first = actual;
            first.prev = null;
        } else {
            actual.prev = toRemove.prev;
            toRemove.prev.next = actual;
        }
        return data;
    }

    public boolean odeberReferenci(T data) {
        Node n=first;
        while(n!=null && n.data!=data) n=n.next;
        if(n==null) return false;
        if(n.prev==null) first=n.next; else n.prev.next=n.next;
        if(n.next==null) last=n.prev; else n.next.prev=n.prev;
        if(actual==n) actual=n.next!=null?n.next:n.prev;
        return true;
    }
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node current = first;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}