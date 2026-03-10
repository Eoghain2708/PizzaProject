package pizza;
import static pizza.Console.*;

import java.util.Objects;

public class MenuItem implements Detailable, Comparable<MenuItem> {
	private String name;
	private double price;
	
	public MenuItem(String name, double price) {
		this.name = validated(name); 
		this.price = validated(price);
	}
	
	
	
	
	private String validated(String val) {
		for (char c : val.toCharArray()) {
			if (!Character.isLetter(c) && c != ' ') {
				return "INVALID NAME";
			}
		}
		return val;
	}
	
	private double validated(double val) {
		if (val < 0) {
			val = 0;
		}
		return val;
	}
	
	
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setName(String val) {
		this.name = validated(val);
	}
	
	public void setPrice(double val) {
		this.price = validated(val);
	}



	@Override
	public int hashCode() {
		return Objects.hash(name, price);
	}

	


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MenuItem other = (MenuItem) obj;
		return Objects.equals(name, other.name)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price);
	}



	@Override
	public void printDetails() {
		p("Name: " + getName());
		p("Price: " + getPrice());
		
	}




	@Override
	public String toString() {
		return "MenuItem [name=" + name + ", price=" + price + "]";
	}




	@Override
	public int compareTo(MenuItem o) {
		return Double.compare(getPrice(), o.getPrice());
	}
}
