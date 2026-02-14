package Interfaces;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface Repository<T extends  Identifiable> {
    T save(T t);
    Optional<T> findById(UUID id);
    List<T> findAll();
}
