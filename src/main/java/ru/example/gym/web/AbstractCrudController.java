package ru.example.gym.web;

import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.example.gym.web.exception.NotFoundException;

import java.util.List;

public abstract class AbstractCrudController<T> {
    private final JpaRepository<T, Long> repository;
    private final String entityName;

    protected AbstractCrudController(JpaRepository<T, Long> repository, String entityName) {
        this.repository = repository;
        this.entityName = entityName;
    }

    @GetMapping
    public List<T> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public T findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(entityName + " с id=" + id + " не найден"));
    }

    @PostMapping
    public ResponseEntity<T> create(@Valid @RequestBody T entity) {
        clearId(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public T update(@PathVariable Long id, @Valid @RequestBody T entity) {
        if (!repository.existsById(id)) {
            throw new NotFoundException(entityName + " с id=" + id + " не найден");
        }
        setId(entity, id);
        return repository.save(entity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException(entityName + " с id=" + id + " не найден");
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    protected void clearId(T entity) {
        setId(entity, null);
    }

    protected abstract void setId(T entity, Long id);
}
