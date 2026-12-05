/**
 * A location-aware key/value entry stored in an {@link APQ}.
 *
 * The entry remembers its current index in the heap array. This is what makes
 * remove(e), replaceKey(e, k) and replaceValue(e, v) possible without searching
 * the whole array (O(1) to find the entry instead of O(n)).
 *
 * Authors: Darwinsh Saint-Jean (40341644), Nassim Saidi (40345885)
 */
public class APQEntry<K extends Comparable<K>, V> {

    private K key;
    private V value;
    private int index; // position in the heap array, kept up to date by Heap on every swap

    public APQEntry(K key, V value, int index) {
        this.key = key;
        this.value = value;
        this.index = index;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    void setKey(K key) {
        this.key = key;
    }

    void setValue(V value) {
        this.value = value;
    }

    int getIndex() {
        return index;
    }

    void setIndex(int index) {
        this.index = index;
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}
