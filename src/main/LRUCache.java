/*
Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.
Implement the LRUCache class:
LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
int get(int key) Return the value of the key if the key exists, otherwise return -1.
void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least recently used key.
The functions get and put must each run in O(1) average time complexity.
Example 1:
Input
["LRUCache", "put", "put",  "get", "put",  "get", "put", "get", "get", "get"]
[[2],        [1, 1], [2, 2], [1],   [3, 3], [2],  [4, 4], [1],  [3],    [4]]
Output
[null, null, null, 1, null, -1, null, -1, 3, 4]

Explanation
LRUCache lRUCache = new LRUCache(2);
lRUCache.put(1, 1); // cache is {1=1}
lRUCache.put(2, 2); // cache is {1=1, 2=2}
lRUCache.get(1);    // return 1
lRUCache.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
lRUCache.get(2);    // returns -1 (not found)
lRUCache.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
lRUCache.get(1);    // return -1 (not found)
lRUCache.get(3);    // return 3
lRUCache.get(4);    // return 4

class LRUCache {
    public LRUCache(int capacity) {
    }
    public int get(int key) {
    }
    public void put(int key, int value) {
    }
}

 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */

import java.util.HashMap;
import java.util.Map;

// Its a Map of Linked list. The values of the map are linked to their value of the Map //

public class LRUCache {

    class Node{
        int key;
        int val;
        Node priv;
        Node next;
    }

    Integer cacheCapacity;
   final Node head = new Node();
   final Node tail = new Node();
    Map<Integer, Node> nodeMap;

    public LRUCache(Integer capacity) {
        nodeMap= new HashMap<>(capacity);
        this.cacheCapacity = capacity;
        head.next=tail;
        tail.priv=head;
    }

    public int get(int key){
        int result=-1;
        Node node=nodeMap.get(key);
        if (node != null){
            result=node.val;
            remove(node);
            add(node);
        }
        return result;
    }

    public void put(int inKey,int inVal){    // It decides whether the node is new or already exists with same key
        Node newNode= new Node();
        newNode.key=inKey;
        newNode.val=inVal;

        Node node=nodeMap.get(inKey);

        if( node != null) {
            remove(node);
            add(newNode);
        }
        else {
            if (nodeMap.size()==cacheCapacity) {
                nodeMap.remove(tail.priv.key); // remove the least recent used node from  Hashmap(nodeMap
                remove(tail.priv); // least recent used node is towards tail from the linked list
            }
            nodeMap.put(inKey,newNode);
            add(newNode);
        }
    }

    public void add(Node newNode){    // link the given node on the TOP(Internal method)
       Node headNext=head.next;
       head.next=newNode;
       newNode.priv=head;
       newNode.next=headNext;
       headNext.priv=newNode;

    }

    public void remove(Node node){      // Detach the given node from the LRU
       Node nextNode=node.next;
       Node privNode=node.priv;
       privNode.next=nextNode;
       nextNode.priv=privNode;
    }




    public static void main(String[] args) {
        LRUCache lru=new LRUCache(3);

        lru.put(1,11);
        lru.put(2,22);
        lru.put(3,33);
        lru.put(5,55);
        lru.put(9,99);
        System.out.println("Val for 1 is: " +lru.get(1));  // -1 as LRU size is 3 and 1,2 are evicted
        System.out.println("Val for 2 is: " +lru.get(2));  // -1 as LRU size is 3 and 1,2 are evicted
        System.out.println("Val for 3 is: " +lru.get(3));  // 33
        System.out.println("Val for 4 is: " +lru.get(4));  // -1 as 4 was never added
        System.out.println("Val for 5 is: " +lru.get(5));
        lru.put(6,66);
        System.out.println("Val for 9 is: " +lru.get(2));  // 99
//        System.out.println("LRU size is: " +lru.nodeMap.size());  // 99

        for (Map.Entry<Integer,Node> entry : lru.nodeMap.entrySet()){
            System.out.println(entry.getKey());
        }
    }

}
