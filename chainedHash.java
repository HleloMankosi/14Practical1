class Node{
    String key;
    String value;
    Node next;

    Node(String key, String value){
        this.key = key;
        this.value = value;
        this.next = null;
    }
}
public class chainedHash{
    private Node[] table;
    private int m;

    public chainedHash(int m){
        this.m = m;
        this.table = new Node[m + 1];
    }
    private int hash(String key){
        int h = key.hashCode() & 0x7fffffff;
        return (h % m) + 1;
    }
    public void insert(String key, String value){
        int i = hash(key);

        if (table[i] == null){
            table[i] = new Node(key, value);
            return
        }
    }
}