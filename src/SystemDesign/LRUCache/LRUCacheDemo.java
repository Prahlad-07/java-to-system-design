/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.LRUCache;

/*
 * Topic: Design an LRU Cache.
 * Problem: Store key-value pairs with limited capacity and evict the least recently used item when the cache is full.
 * Core Entities: LruCache, Node, hash map, and doubly linked list.
 * Important 1: The interview goal is usually O(1) get and O(1) put using a map plus a linked list.
 * Important 2: Recent usage should update node position, otherwise eviction order becomes wrong.
 * Interview Focus: This is one of the highest value data-structure design problems for freshers and interns.
 */
import java.util.HashMap;
import java.util.Map;

public class LRUCacheDemo {
    public static void main(String[] args) {
        LruCache<Integer, String> cache = new LruCache<>(3);
        cache.put(1, "Java");
        cache.put(2, "OOP");
        cache.put(3, "System Design");
        cache.get(1);
        cache.put(4, "Collections");

        cache.printState();
        System.out.println("Get 2: " + cache.get(2));
        System.out.println("Get 1: " + cache.get(1));
    }
}

class LruCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K, V>> index = new HashMap<>();
    private final Node<K, V> head = new Node<>(null, null);
    private final Node<K, V> tail = new Node<>(null, null);

    LruCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.previous = head;
    }

    public V get(K key) {
        Node<K, V> node = index.get(key);
        if (node == null) {
            return null;
        }
        moveToFront(node);
        return node.value;
    }

    public void put(K key, V value) {
        Node<K, V> existingNode = index.get(key);
        if (existingNode != null) {
            existingNode.value = value;
            moveToFront(existingNode);
            return;
        }

        if (index.size() == capacity) {
            Node<K, V> leastRecentlyUsed = tail.previous;
            remove(leastRecentlyUsed);
            index.remove(leastRecentlyUsed.key);
        }

        Node<K, V> newNode = new Node<>(key, value);
        addAfterHead(newNode);
        index.put(key, newNode);
    }

    public void printState() {
        Node<K, V> current = head.next;
        System.out.print("Cache state from most recent to least recent: ");
        while (current != tail) {
            System.out.print("[" + current.key + "=" + current.value + "] ");
            current = current.next;
        }
        System.out.println();
    }

    private void moveToFront(Node<K, V> node) {
        remove(node);
        addAfterHead(node);
    }

    private void addAfterHead(Node<K, V> node) {
        node.next = head.next;
        node.previous = head;
        head.next.previous = node;
        head.next = node;
    }

    private void remove(Node<K, V> node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
    }
}

class Node<K, V> {
    final K key;
    V value;
    Node<K, V> previous;
    Node<K, V> next;

    Node(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
