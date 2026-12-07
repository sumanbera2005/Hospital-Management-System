package hospital.repository;

import hospital.exceptions.DuplicateRecordException;
import hospital.exceptions.RecordNotFoundException;
import hospital.interfaces.IRepository;
import java.util.*;
import java.util.function.Function;


// InMemoryRepository is a generic class that implements the IRepository interface.
public class InMemoryRepository<T,ID> implements IRepository<T,ID> {
    private final Map<ID,T> records = new LinkedHashMap<>();
    private final Function<T,ID> idExtractor;

    public InMemoryRepository(Function<T,ID> idExtractor) {
        this.idExtractor = idExtractor;
    }

    @Override
    public void save(T entity) {
        ID id = idExtractor.apply(entity);
        if (records.containsKey(id)) {
            throw new DuplicateRecordException("Record with id " + id + " already exists");
        }
        records.put(id, entity);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(records.values());
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(records.get(id));
    }

    @Override 
    public void update(ID id, T entity) {
        if(!records.containsKey(id)) {
            throw new RecordNotFoundException("Record with id " + id + " not found");
        }
        if(!id.equals(idExtractor.apply(entity))) {
            throw new IllegalArgumentException("Id mismatch");
        }
        records.put(id, entity);
    }

    @Override
    public void delete(ID id) {
        if(records.remove(id) == null) {
            throw new RecordNotFoundException("Record with id " + id + " not found");
        }
    }
}
