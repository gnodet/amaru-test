package com.github.gnodet.test;

import java.util.Objects;

public class HashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;

    private final LinkedList<Entry<K, V>>[] buckets;
    private int size;

    private static class Entry<K, V> {
        final K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public HashMap() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public HashMap(int capacity) {
        buckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    public void put(K key, V value) {
        int index = bucketIndex(key);
        LinkedList<Entry<K, V>> bucket = buckets[index];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (Objects.equals(entry.key, key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry<>(key, value));
        size++;
    }

    public V get(K key) {
        int index = bucketIndex(key);
        LinkedList<Entry<K, V>> bucket = buckets[index];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (Objects.equals(entry.key, key)) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean remove(K key) {
        int index = bucketIndex(key);
        LinkedList<Entry<K, V>> bucket = buckets[index];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (Objects.equals(entry.key, key)) {
                bucket.remove(entry);
                size--;
                return true;
            }
        }
        return false;
    }

    public boolean containsKey(K key) {
        int index = bucketIndex(key);
        LinkedList<Entry<K, V>> bucket = buckets[index];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (Objects.equals(entry.key, key)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    private int bucketIndex(K key) {
        if (key == null) {
            return 0;
        }
        return Math.floorMod(key.hashCode(), buckets.length);
    }
}
