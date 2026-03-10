package pizza;

import java.util.*;

public class Order<T extends MenuItem> {
	private List<T> items = new ArrayList<>();
	
	public Order(ArrayList<T> items) {
		this.items = Objects.requireNonNull(items);
	}
	
	public List<T> getItems() {
		return items;
	}
	
	public void addItem(T item) {
		items.add(item);
	}
	
	public void addItems(Collection<T> items) {
		items.addAll(items);
	}

}
