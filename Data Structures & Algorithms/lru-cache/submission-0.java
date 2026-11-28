class LRUCache {

    private Map<Integer, ListNode> values;
    private int capacity;
    private ListNode sentinelHead;
    private ListNode sentinelTail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        values = new HashMap<>();
        sentinelHead = new ListNode(-1, -1);
        sentinelTail = new ListNode(-1, -1);

        sentinelHead.next = sentinelTail;
        sentinelTail.prev = sentinelHead;
    }
    
    public int get(int key) {

        if (values.containsKey(key)) {
            ListNode node = values.get(key);

            // remove node from current position
            node.prev.next = node.next;
            node.next.prev = node.prev;
            node.next = null;
            node.prev = null;

            // add node to head of the list
            node.next = sentinelHead.next;
            sentinelHead.next.prev = node;
            node.prev = sentinelHead;
            sentinelHead.next = node;
            
            // printList(String.format("after get %d", key));
            return node.value;
        }

        return -1;
    }
    
    public void put(int key, int value) {
        
        ListNode node = null;
        if (values.containsKey(key)) {
            node = values.get(key);
            node.value = value;

            // remove node from the current position
            node.prev.next = node.next;
            node.next.prev = node.prev;
            node.next = null;
            node.prev = null;
        } else {
            node = new ListNode(key, value);
            node.value = value;

            // add node to hash map
            values.put(key, node);
        }

        // add node to the head of the list
        node.next = sentinelHead.next;
        sentinelHead.next.prev = node;
        node.prev = sentinelHead;
        sentinelHead.next = node;

        // if size is more than capacity, remove the last element from the list
        if (values.size() > capacity) {
            ListNode nodeToRemove = sentinelTail.prev;
            nodeToRemove.prev.next = nodeToRemove.next;
            nodeToRemove.next.prev = nodeToRemove.prev;
            nodeToRemove.next = null;
            nodeToRemove.prev = null;

            values.remove(nodeToRemove.key);
        }

        // printList(String.format("after put %d -> %d", key, value));
    }

    private void printList(String prefix) {

        ListNode curr = sentinelHead.next;
        List<String> values = new ArrayList<>();
        while (curr != null) {
            values.add(String.format("[%d -> %d]", curr.key, curr.value));
            curr = curr.next;
        }
        values.remove(values.size() - 1);

        ListNode curr2 = sentinelTail.prev;
        List<String> values2 = new ArrayList<>();
        while (curr2 != null) {
            values2.add(String.format("[%d -> %d]", curr2.key, curr2.value));
            curr2 = curr2.prev;
        }
        values2.remove(values2.size() - 1);

        System.out.println(prefix + " F: " + values);
        // System.out.println("R: " + values2);
        // System.out.println();
    }

    
}

class ListNode {
    public int key;
    public int value; 
    public ListNode prev;
    public ListNode next;

    public ListNode(int key, int value) {
        this.value = value;
        this.key = key;
    }
}