package Avien_MySql_SpringBot.AMSG.web;

import Avien_MySql_SpringBot.AMSG.entity.Customer;
import Avien_MySql_SpringBot.AMSG.repo.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Customer> create(@Valid @RequestBody Customer input) {
        if (repo.findByEmail(input.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        Customer saved = repo.save(input);
        return ResponseEntity.created(URI.create("/api/customers/" + saved.getId())).body(saved);
    }

    // READ ALL
    @GetMapping
    public List<Customer> list() {
        return repo.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Customer> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // SEARCH by name
    @GetMapping("/search")
    public List<Customer> search(@RequestParam String q) {
        return repo.findByNameContainingIgnoreCase(q);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @Valid @RequestBody Customer input) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setName(input.getName());
                    existing.setEmail(input.getEmail());
                    return ResponseEntity.ok(repo.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
