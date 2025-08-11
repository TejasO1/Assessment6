package com.hdfc.policy.repository;

import com.hdfc.policy.models.Identifiable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Generic repository using bounded generics (T extends Identifiable).
 * Thread-safe backing map.
 */
public class Repository<T extends Identifiable> {
    protected final Map<String, T> store = new ConcurrentHashMap<>();

    public void add(T obj) {
        store.put(obj.getId(), obj);
    }

    public Optional<T> getById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public T remove(String id) {
        return store.remove(id);
    }

    public List<T> listAll() {
        return new ArrayList<>(store.values());
    }

    public Map<String, T> getMap() {
        return Collections.unmodifiableMap(store);
    }
}
