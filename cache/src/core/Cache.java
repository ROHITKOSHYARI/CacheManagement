package core;

/**
 *
 * A generic key-value cache abstraction.
 * <p>
 * defines the minimal contract that a cache implementation can follow
 * implementation must contain evection strategies and concurrency models
 * and storage mechanisms internally,
 *
 * @param <K>
 * @param <V>
 */
public interface Cache<K,V>{
    /**
     * retrives the value associated by the given key
     *
     *
     * @param key the key whose associated value is to be returned
     * @return the value mapped to the key or null if not present
     */
    V get(K key);

    /**
     *
     * associates the specific value with the specific key in the cache.
     * if the cache previously contains a mapping of the key then,
     * the old value is replaced
     *
     * @param key the key with which the specific value is to be associated
     * @param value the value to be associated with the key
     */
    void put(K key, V value);

    /**
     * remove the mapping of the key if it is present in the
     *
     * @param key the key whose mapping is to be removed
     */
    void delete(K key);

    /**
     * return the total key-value mapping currently stored in the cache
     *
     * @return the number of entries in the cache
     */
    int size();

}
