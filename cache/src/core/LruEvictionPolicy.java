package core;

import java.util.HashMap;
import java.util.Map;

public class LruEvictionPolicy<K> implements EvictionPolicy<K> {



    private static class Node<K>{
        K key;
        Node next;
        Node prev;

        Node (K key){
            this.key = key;
        }
    }

    private final Map<K , Node<K>> index;
    private final Node<K> head;
    private final Node<K> tail;

    public LruEvictionPolicy() {
        this.index = new HashMap<>();
        this.head = new Node<>(null);
        this.tail = new Node<>(null);

        head.next = tail;
        tail.prev = head;
    }

    @Override
    public void onInsert(K key) {
        if(index.containsKey(key)){
            onAccess(key);
            return;
        }
        Node<K> node = new Node<>(key);
        insertAtHead(node);
        index.put(key,node);
    }

    @Override
    public void onAccess(K key) {
        Node<K> node = index.get(key);
        removeNode(node);
        insertAtHead(node);
    }

    @Override
    public void onRemove(K key) {
        if(index.containsKey(key)) {
            Node<K> node = index.remove(key);
            removeNode(node);
        }
    }

    @Override
    public K evictKey() {
        if(head.next == tail){
            return null; // nothing  to evict
        }
        Node<K> lru = tail.prev;
        removeNode(lru);
        index.remove(lru.key);
        return lru.key;
    }

    @Override
    public int size() {
        return index.size();
    }

    public void insertAtHead(Node<K> node){
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }
    public void removeNode(Node<K> node){
        node.prev.next = node.next;
        node.next.prev = node.prev;

        node.prev = null;
        node.next = null;

    }
}
