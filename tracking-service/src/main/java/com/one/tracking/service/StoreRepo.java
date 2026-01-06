package com.one.tracking.service;

import com.one.tracking.entity.Store;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;

@Component
public class StoreRepo {
    private final Map<String, Store> stores = new ConcurrentHashMap<>();
    public void upsert(Store store) { stores.put(store.storeId(), store); }
    public Collection<Store> all() { return stores.values(); }
}