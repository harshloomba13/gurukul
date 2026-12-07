/*
LRU Cache

Problem: Design a data structure that follows the constraints of a Least
Recently Used (LRU) cache.

Implement the LRUCache class:
- LRUCache(int capacity) initialize the LRU cache with positive size capacity
- int get(int key) return the value of the key if it exists, otherwise return -1
- void put(int key, int value) update or insert the value. If the number of keys
  exceeds capacity, evict the least recently used key

Both get and put must run in O(1) average time complexity.

Nutanix high-priority question.
*/

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }
        node = new Node(key, value);
        map.put(key, node);
        addAfterHead(node);
        if (map.size() > capacity) {
            Node leastRecent = tail.prev;
            remove(leastRecent);
            map.remove(leastRecent.key);
        }
    }

    private void moveToFront(Node node) {
        remove(node);
        addAfterHead(node);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addAfterHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1));
        cache.put(3, 3);
        System.out.println(cache.get(2));
        System.out.println(cache.get(3));
    }
}
