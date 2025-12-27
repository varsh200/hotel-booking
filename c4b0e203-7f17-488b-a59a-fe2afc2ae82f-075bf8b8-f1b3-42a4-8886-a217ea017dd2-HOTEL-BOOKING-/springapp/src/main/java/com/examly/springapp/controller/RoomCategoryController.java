
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;



@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryRepo roomCategoryRepo;

    @PostMapping
    public ResponseEntity<?> createRoomCategory(@RequestBody(required = false) RoomCategory category) {
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(roomCategoryRepo.save(category));
    }

    @GetMapping
    public ResponseEntity<?> getAllRoomCategories() {
        List<RoomCategory> list = roomCategoryRepo.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }
@GetMapping("/{id}")
public ResponseEntity<?> getRoomCategoryById(@PathVariable Long id) {

    RoomCategory category = roomCategoryRepo.findById(id).orElse(null);

    if (category == null) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Room category not found");
    }

    return ResponseEntity.ok(category);
}


    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoomCategory(@PathVariable Long id,
                                                @RequestBody RoomCategory category) {
        RoomCategory existing = roomCategoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Room category not found"));
        existing.setCategoryName(category.getCategoryName());
        return ResponseEntity.ok(roomCategoryRepo.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoomCategory(@PathVariable Long id) {
        roomCategoryRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public Page<RoomCategory> paginate(@PathVariable int page,
                                       @PathVariable int size) {
        return roomCategoryRepo.findAll(
                PageRequest.of(page, size, Sort.by("categoryId"))
        );
    }
}
