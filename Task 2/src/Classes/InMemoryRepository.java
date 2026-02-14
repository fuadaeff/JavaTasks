package Classes;

import Interfaces.Identifiable;
import Interfaces.Repository;

import java.util.*;

public class InMemoryRepository<T extends Identifiable> implements Repository<T> {
    private Map<UUID,T> map = new HashMap<>();
    public T save(T t){
        map.put(t.getId(),t);
        return t;
    }
    public Optional<T> findById(UUID id){
        return Optional.ofNullable(map.get(id));
    }
    public List<T> findAll(){
        return new ArrayList<>(map.values());
    }
}
