package Interfaces;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

public interface Repository<T extends Identifiable> {
    T save(T entity);
    Optional<T> findById(UUID id);
    List<T> findAll();
    boolean deleteById(UUID id);
}

