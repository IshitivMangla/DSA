public class HashTable {
    private HashNode[] buckets;
    private int numOfBuckets;
    private int size;

    public HashTable(){
        this(10);
    }

    public HashTable(int capacity){
        this.numOfBuckets = capacity;
        this.buckets = new HashNode[capacity];
        this.size = 0;
    }

    private class HashNode{
        private Integer key;
        private String value;
        private HashNode next;

        public HashNode(Integer key, String value){
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    public void put(Integer key, String value){
        if(key==null || value == null){
            throw new IllegalArgumentException("Key or Value is null !!!");
        }
        int bucketIndex = getBucketIndex(key);
        HashNode head = buckets[bucketIndex];
        while (head != null) {
            if(head.key.equals(key)){
                head.value = value;
                return;
            }
            head = head.next;
        }
        size++;
        head = buckets[bucketIndex];
        HashNode node = new HashNode(key, value);
        node.next = head;
        buckets[bucketIndex] = node;
    }

    public String get(Integer key){
        if(key==null){
            throw new IllegalArgumentException("Key is null !!!");
        }
        int bucketIndex = getBucketIndex(key);
        HashNode head = buckets[bucketIndex];
        while (head != null) {
            if(head.key.equals(key)){
                return head.value;
            }
            head = head.next;
        }
        return null;
    }

    public String remove(Integer key){
        if(key==null){
            throw new IllegalArgumentException("Key is null !!!");
        }
        int bucketIndex = getBucketIndex(key);
        HashNode head = buckets[bucketIndex];
        HashNode prev = null;
        while (head != null) {
            if(head.key.equals(key)){
                break;
            }
            prev = head;
            head = head.next;
        }
        if(head==null){return null;}
        size--;
        if(prev!=null){
            prev.next = head.next;
        }
        else{
            buckets[bucketIndex] = head.next;
        }
        return head.value;
    }

    private int getBucketIndex(Integer key){
        return key % numOfBuckets;
    }

    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size == 0;
    }

    public static void main(String[] args) {
        HashTable table = new HashTable();
        table.put(11, "Rohan");
        table.put(56, "Vicky");
        table.put(78, "Ishika");
        table.put(86, "Hina");
        table.put(17, "Roshan");
        System.out.println(table.size());

    }

}