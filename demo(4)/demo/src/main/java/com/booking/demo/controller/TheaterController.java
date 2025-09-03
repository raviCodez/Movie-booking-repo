package com.booking.demo.controller;

import com.booking.demo.dto.TheaterDTO;
import com.booking.demo.entity.Theater;
import com.booking.demo.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {
    @Autowired
    private TheaterService theaterService;

    // ===== Admin APIs =====
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<Theater> addTheater(@RequestBody TheaterDTO theaterDto) {
        return ResponseEntity.ok(theaterService.addTheater(theaterDto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{id}")
    public ResponseEntity<Theater> updateTheater(@PathVariable Long id, @RequestBody TheaterDTO theaterDto) {
        return ResponseEntity.ok(theaterService.updateTheater(id, theaterDto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTheater(@PathVariable Long id) {
        theaterService.deleteTheater(id);
        return ResponseEntity.noContent().build();
    }

    // ===== Public API =====
    @GetMapping("/by-location")
    public ResponseEntity<List<Theater>> getTheatersByLocation(@RequestParam String location) {
        return ResponseEntity.ok(theaterService.getTheatersByLocation(location));
    }
}
