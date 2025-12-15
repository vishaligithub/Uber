package redis;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class LRUEvictionPolicy<K> implements EvictionPolicy<K>{
    private final Map<K, Node<K>> map = new HashMap<>();
    private Node<K> head;
    private Node<K> tail;

    public static class Node<K> {
        K key;
        Node<K> prev;
        Node<K> next;
        public Node(K key){
            this.key = key;
        }
    }

    private final ReentrantLock lock = new ReentrantLock();

    @Override
    public void keyAccessed(K key) {
        try {
            lock.lock();
            if (map.containsKey(key)){
                Node<K> node = map.get(key);
                removeNode(node);
                addToHead(node);
                map.put(key, node);
            }
        }finally {
            lock.unlock();
        }
    }

    @Override
    public void keyAdded(K key) {
        Node<K> kNode = new Node<>(key);
        try {
            lock.lock();
            addToHead(kNode);
            map.put(key,kNode);
        }finally {
            lock.unlock();
        }
    }

    @Override
    public void keyRemoved(K key) {
        try {
            lock.lock();
            if (map.containsKey(key)){
                Node<K> node = map.get(key);
                removeNode(node);
            }

        }finally {
            lock.unlock();
        }
    }

    @Override
    public K evictKey() {
        try {
            lock.lock();
            if (tail == null)
                return null;
            else  {
                K key = tail.key;
                removeNode(tail);
                map.remove(key);
                return key;
            }
        }finally {
            lock.unlock();
        }
    }

    private void addToHead(Node<K> node){
        node.prev = null;
        if (head!=null){
            head.prev = node;
            node.next = head;
        }
        head = node;

        if (tail==null){
            tail = node;
        }
    }

    private void removeNode(Node<K> node){
        if (node == head){
            node.next.prev = null;
            head = node.next;
        }else if (node == tail){
            node.prev.next = null;
            tail = node.prev;
        }else {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        map.remove(node.key);
    }


}
