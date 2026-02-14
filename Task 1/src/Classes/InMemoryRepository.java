package Classes;

import Interfaces.Identifiable;
import Interfaces.Repository;


import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

public class InMemoryRepository<T extends Identifiable> implements Repository<T> {
    private final Map<UUID,T> store = new HashMap<>();
    public T save(T entity){
        store.put(entity.getId(),entity);
        return entity;
    }
    public Optional<T> findById(UUID id){
        return Optional.ofNullable(store.get(id));
    }
    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }
    public boolean deleteById(UUID id) {
        return store.remove(id) != null;
    }
}
