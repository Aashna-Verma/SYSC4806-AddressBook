package org.example;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buddies")
public class BuddyInfoController {

    private final BuddyInfoRepository repo;

    public BuddyInfoController(BuddyInfoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Iterable<BuddyInfo> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<BuddyInfo> one(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<BuddyInfo> byName(@RequestParam String name) {
        return repo.findByName(name);
    }

    @PostMapping
    public BuddyInfo create(@RequestBody BuddyInfo b) { return repo.save(b); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
