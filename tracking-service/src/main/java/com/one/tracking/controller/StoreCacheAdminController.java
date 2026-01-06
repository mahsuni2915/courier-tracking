package com.one.tracking.controller;

import com.one.tracking.bootstrap.StoreRefreshJob;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/store-cache")
public class StoreCacheAdminController {

    private final StoreRefreshJob storeRefreshJob;

    public StoreCacheAdminController(StoreRefreshJob job) {
        this.storeRefreshJob = job;
    }

    @PostMapping("/refresh")
    public String refresh() {
        int count = storeRefreshJob.refreshNow();
        return "cached=" + count;
    }
}