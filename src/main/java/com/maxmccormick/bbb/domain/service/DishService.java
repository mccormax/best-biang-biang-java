package com.maxmccormick.bbb.domain.service;

import com.maxmccormick.bbb.domain.store.Store;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DishService {

    private Store store;

    @Autowired public DishService(final Store store) {
        this.store = store;
    }


}
