package com.jona.service;

import com.jona.entity.Store;

import java.util.List;

public interface StoreService {

    Store createStore(Store store);

    List<Store> getAllStores();

    Store getStoreById(Long id);

    void deleteStore(Long id);
}
