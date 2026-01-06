package com.one.tracking.controller;

import com.one.tracking.repostitory.CourierStoreEntryRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entries")
public class EntryReadController {

    private final CourierStoreEntryRepository repo;

    public EntryReadController(CourierStoreEntryRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/count")
    public long count() {
        return repo.count();
    }
}