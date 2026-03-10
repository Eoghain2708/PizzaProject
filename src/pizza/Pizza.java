package pizza;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import static pizza.Console.*;

public class Pizza extends MenuItem {
	
	public enum Topping {
		PEPPERS(1), ONIONS(1), HAM(0), STEAK(0), 
		CHICKEN(0), OLIVES(1), SAUSAGE(0),
		PEPPERONI(0), EXTRACHEESE(1), PINEAPPLE(1), BEEF(0);
		
		
		// 1 = vegetarian 0 = meaty
		private int vegVal;
		
		Topping(int val) {
			this.vegVal = val;
		}
		
		public int val() {
			return vegVal;
		}
	}
	
	private final int size;
	private Set<Topping> toppings = new HashSet<>();
	private final static double TOPPING_PRICE = 0.5;

	public Pizza(int size) {
		super("Pizza", 0);
		this.size = validated(size);
		setPrice((double) size);
	}
	
	public Pizza(int size, Set<Topping> toppings) {
		super(toppings.size() > 0 ? "Custom Pizza" : "Pizza", 0);
		this.size = size;
		this.toppings = validated(toppings);
		setPrice(((double) size) + (toppings.size() * TOPPING_PRICE));
	}
	
	
	public int getSize() { 
		return size;
	}
	
	public void addTopping(Topping t) {
		if (toppings.add(Objects.requireNonNull(t))) { 
			p("Topping added");
			incrementPriceForToppings();
		} else {
			p("Topping could not be added");
		}
		
		setName("Custom Pizza");
	}
	
	public void addToppings(Collection<Topping> ts) {
		for (Topping t : ts) {
			toppings.add(Objects.requireNonNull(t));
			incrementPriceForToppings();
		}
		setName("Custom Pizza");
	}
	
	public void removeTopping(Topping t) {
		if (toppings.remove(t)) {
			p("Topping " + t.toString() + " removed");
		} else {
			p("Topping was not present and could not be removed");
			p("Toppings: " + toppings);
		}
	}
	
	public Set<Topping> getToppings() { 
		return toppings;
	}
	
	
	public boolean isVegetarian() {
		for (Topping t : getToppings()) {
			if (t.val() == 0) return false;
		}
		return true;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(size, toppings);
	}


	@Override
	public String toString() {
		return "Pizza [size=" + size + ", toppings=" + toppings + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pizza other = (Pizza) obj;
		return size == other.size && Objects.equals(toppings, other.toppings);
	}
	
	
	private int validated(int val) {
		if (val < 8) { return 8; }
		if (val > 16) { return 16; }
		return val;
	}
	
	private Set<Topping> validated(Set<Topping> t) {
		Objects.requireNonNull(t);
		return t;
	}
	
	private void incrementPriceForToppings() {
		setPrice((getPrice() + TOPPING_PRICE));
	}
	

	
	
	
	

}
