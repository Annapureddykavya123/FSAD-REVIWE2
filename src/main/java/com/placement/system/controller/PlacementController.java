package com.placement.system.controller;

import com.placement.system.entity.Placement;
import com.placement.system.repository.PlacementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/placements")
public class PlacementController {

    @Autowired
    private PlacementRepository repo;

    @PostMapping
    public Placement addPlacement(@RequestBody Placement p) {
        return repo.save(p);
    }

    @GetMapping
    public List<Placement> getAllPlacements() {
        return repo.findAll();
    }
}