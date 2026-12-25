package SystemAndMain;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GenericStorage<T> {
	private final List<T> items = new ArrayList<>();

	public void add(T item) {
		items.add(item);
	}

	public List<T> getAll() {
		return items;
	}

	public void clear() {
		items.clear();
	}

	public static <E> String displayCollection(Collection<E> collection) {
		StringBuilder sb = new StringBuilder();
		for (E item : collection) {
			sb.append(item.toString()).append("\n");
		}
		return sb.toString();
	}
}