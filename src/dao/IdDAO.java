package dao;
import java.util.List;

public interface IdDAO<T>{
	T findById(int id);
	List<T> getAll();
	void update(T object);
	void delete(T object);
	int add(T object);
}
