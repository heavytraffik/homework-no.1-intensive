package ru.aston.homework;

public class SimpleHashMap<K, V> {

    private static final class Node<K, V> {
        final int hash;
        final K key;
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] table;
    private int size;
    private int threshold;
    private final float loadFactor;

    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int MAX_CAPACITY = 1 << 30;

    @SuppressWarnings("unchecked")
    public SimpleHashMap() {
        this(DEFAULT_INITIAL_CAPACITY, 0.75f);
    }

    @SuppressWarnings("unchecked")
    public SimpleHashMap(int initialCapacity, float loadFactor) {
        if (initialCapacity < 0) throw new IllegalArgumentException("Illegal initial capacity: " + initialCapacity);
        if (loadFactor <= 0 || Float.isNaN(loadFactor)) throw new IllegalArgumentException("Illegal load factor: " + loadFactor);

        int capacity = tableSizeFor(initialCapacity);
        this.loadFactor = loadFactor;
        this.table = (Node<K, V>[]) new Node[capacity];
        this.threshold = (int) (capacity * loadFactor);
    }

    private static int tableSizeFor(int cap) {
        int n = cap - 1;
        n |= n >>> 1;
        n |= n >>> 2;
        n |= n >>> 4;
        n |= n >>> 8;
        n |= n >>> 16;
        return (n < 0) ? 1 : (n >= MAX_CAPACITY ? MAX_CAPACITY : n + 1);
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] oldTable = table;
        int oldCapacity = oldTable.length;
        int newCapacity = oldCapacity << 1;
        if (newCapacity <= 0) return;
        Node<K, V>[] newTable = (Node<K, V>[]) new Node[newCapacity];

        for (int i = 0; i < oldCapacity; i++) {
            Node<K, V> e = oldTable[i];
            while (e != null) {
                Node<K, V> next = e.next;
                int idx = (e.hash & 0x7FFFFFFF) % newCapacity;
                e.next = newTable[idx];
                newTable[idx] = e;
                e = next;
            }
        }

        table = newTable;
        threshold = (int) (newCapacity * loadFactor);
    }

    private int indexFor(int hash, int length) {
        return (hash & 0x7FFFFFFF) % length;
    }

    public V get(K key) {
        int hash = (key == null) ? 0 : key.hashCode();
        int idx = indexFor(hash, table.length);
        for (Node<K, V> e = table[idx]; e != null; e = e.next) {
            if (e.hash == hash && (key == null ? e.key == null : key.equals(e.key))) {
                return e.value;
            }
        }
        return null;
    }

    public V put(K key, V value) {
        int hash = (key == null) ? 0 : key.hashCode();
        int idx = indexFor(hash, table.length);

        for (Node<K, V> e = table[idx]; e != null; e = e.next) {
            if (e.hash == hash && (key == null ? e.key == null : key.equals(e.key))) {
                V old = e.value;
                e.value = value;
                return old;
            }
        }

        Node<K, V> newNode = new Node<>(hash, key, value, table[idx]);
        table[idx] = newNode;
        size++;

        if (size >= threshold) {
            resize();
        }
        return null;
    }

    public V remove(K key) {
        int hash = (key == null) ? 0 : key.hashCode();
        int idx = indexFor(hash, table.length);
        Node<K, V> prev = null;
        for (Node<K, V> e = table[idx]; e != null; e = e.next) {
            if (e.hash == hash && (key == null ? e.key == null : key.equals(e.key))) {
                if (prev == null) {
                    table[idx] = e.next;
                } else {
                    prev.next = e.next;
                }
                V oldValue = e.value;
                e.value = null;
                e.next = null;
                size--;
                return oldValue;
            }
            prev = e;
        }
        return null;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}
