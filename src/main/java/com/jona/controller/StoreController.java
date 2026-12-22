package com.jona.controller;

import com.jona.entity.Store;
import com.jona.service.StoreService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @PostMapping
    public Store create( @Valid @RequestBody Store store) {
        return storeService.createStore(store);
    }

    @GetMapping
    public List<Store> getAll() {
        return storeService.getAllStores();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        storeService.deleteStore(id);
    }
}
