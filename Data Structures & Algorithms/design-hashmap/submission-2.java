class MyHashMap {

    class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    int size = 10000;

    public int hash(int key) {
        return key%size;
    }

    Node[] buckets;

    public MyHashMap() {
        buckets = new Node[size];
    }
    
    public void put(int key, int value) {
        int index = hash(key);

        Node curr = buckets[index];

        while(curr!=null)
        {
            if(curr.key == key)
            {
                curr.value = value;
                return;
            }
            
            curr = curr.next;
        }

        Node newNode = new Node(key,value);
        newNode.next = buckets[index];
        buckets[index] = newNode;   
    }
    
    public int get(int key) {
        int index = hash(key);
        Node curr = buckets[index];

        while(curr!=null)
        {
            if(curr.key == key)
            return curr.value;

            curr=curr.next;
        }

        return -1;
        
    }
    
    public void remove(int key) {
        int index = hash(key);

        
        Node prev =buckets[index];
        Node curr = buckets[index];

        if(prev!= null && prev.key == key) {
           buckets[index] = prev.next;
        }

        while(curr!=null) {

            if(curr.key == key) {
                prev.next=curr.next;
            }

            prev = curr;
            curr = curr.next;

        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */