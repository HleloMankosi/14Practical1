public class openHash {
    private KeyValuePair[] table;
    private int m;
    private int M;

    public openHash(int m){
        this.m = m;
        this.table = new KeyValuePair[m + 1];
    }
    private int hash(String key){
        int h = key.hashCode() & 0x7fffffff;
        return (h % m) + 1;
    }
    public void insert(String key, String value){
        int i = hash(key);
        int start = i;

        while (table[i] != null){
            if (table[i].key.equals(key)){
                table[i].value = value;
                return;
            }
            i = (i % m) + 1;
            if ( i == start) return;
        }
        table[i] = new KeyValuePair(key, value);
    }
    public String lookup(String key){
        int i = hash(key);
        int start = i;

        while (table[i] != null){
            if (table[i].key.equals(key)){
                return table[i].value;
            }
            i = (i % m) + 1;
            if (i == start) break;
        }
        return null;
    }
    public boolean isInTable(String key){
        return lookup(key) != null;
    }
}

