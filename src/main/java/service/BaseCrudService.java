package service;

import java.util.List;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.Supplier;

public abstract class BaseCrudService<T> {

  private final IntFunction<T> getByIdOperation;
  private final Supplier<List<T>> getAllOperation;
  private final Function<T, T> updateOperation;
  private final IntPredicate deleteOperation;

  protected BaseCrudService(
      IntFunction<T> getByIdOperation,
      Supplier<List<T>> getAllOperation,
      Function<T, T> updateOperation,
      IntPredicate deleteOperation) {
    this.getByIdOperation = getByIdOperation;
    this.getAllOperation = getAllOperation;
    this.updateOperation = updateOperation;
    this.deleteOperation = deleteOperation;
  }

  public T getById(int id) {
    return getByIdOperation.apply(id);
  }

  public List<T> getAll() {
    return getAllOperation.get();
  }

  public T update(T entity) {
    return updateOperation.apply(entity);
  }

  public boolean delete(int id) {
    return deleteOperation.test(id);
  }
}
