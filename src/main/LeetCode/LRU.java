package LeetCode;

import java.util.HashMap;
import java.util.Map;

public class LRU {
    int capacity;
    HashMap<Integer, Node> nodeMap;
    Node head;
    Node tail;

    class Node{
        int key;
        int value;
        Node next;
        Node priv;
    }

    public LRU(int capacity){
        this.capacity=capacity;
        head=new Node();
        tail=new Node();
        head.next=tail;
        tail.priv=head;
        nodeMap = new HashMap<>();
    }

    public synchronized int get(int key){
        Node node=nodeMap.get(key);
        if (node != null){
            removeNode(node);
            addNode(node);
            return node.value;

        }
        return -1;
    }

    public void put(int key, int val){

        Node newNode= new Node();
        newNode.key=key;
        newNode.value=val;
        Node oldNode=nodeMap.get(key);
        if ( oldNode != null){
            removeNode(oldNode);
            addNode(newNode);
        }
        else{
            if (nodeMap.size() == capacity){
                nodeMap.remove(tail.priv.key);
                removeNode(tail.priv);
            }

            nodeMap.put(key,newNode);
            addNode(newNode);
        }


    }

    public void addNode(Node newNode){
        Node headNext=head.next;
        head.next=newNode;
        newNode.priv=head;
        newNode.next=headNext;
        headNext.priv=newNode;

    }

    public void removeNode(Node oldNode){
        Node nodePriv=oldNode.priv;
        Node nodeNext=oldNode.next;
        nodePriv.next=nodeNext;
        nodeNext.priv=nodePriv;

    }

    public static void main(String[] args) {
        LRU lru=new LRU(2);
        lru.put(1,11);
        lru.put(2,22);
        System.out.println(lru.get(1));
        lru.put(3,33);
//        System.out.println(lru.get(2));
//        lru.put(4,44);
//        System.out.println(lru.get(2));
//        System.out.println(lru.get(3));

        for (Map.Entry<Integer, Node> entry : lru.nodeMap.entrySet()){
            System.out.println(entry.getKey());
        }
    }

}
