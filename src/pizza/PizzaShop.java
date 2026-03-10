package pizza;
import static pizza.Console.*;

import java.io.BufferedReader;

import java.io.FileReader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

import java.util.Set;

import pizza.Pizza.Topping;

public class PizzaShop {
	
	public static void main(String[] args) {
		ArrayList<MenuItem> listOne = parseOrders("src/assets/OrderList-1-BasicOnly.csv");
		ArrayList<MenuItem> listTwo = parseOrders("src/assets/OrderList-2-PizzasOnly.csv");
		ArrayList<MenuItem> listThree = parseOrders("src/assets/OrderList-3-Full.csv");
		
		System.out.println(listOne);
		System.out.println(listTwo);
		System.out.println(listThree);
		
	}
	
	// can use a wildcard because order is bound to use MenuItem or subclass
	public static void printReceipt(Order<?> order) {
		double finalPrice = 0.0;
		for (MenuItem t : order.getItems()) {
			p("Item: " + t.getName());
			p("Price: " + "$"+t.getPrice());
			if (t instanceof Pizza) {
				Pizza pz = (Pizza) t;
				p("Size: " + pz.getSize() + "inches");
				p(pz.getName().equals("Custom Pizza") ? "Toppings: " + pz.getToppings().toString() : "No toppings.");
			}
			finalPrice += t.getPrice();
		}
		p("Total price: " + finalPrice);
	}
	
	
	public static int findVeggies(ArrayList<? extends MenuItem> items) {
		int res = 0;
		for (MenuItem item: items) {
			if (item instanceof Pizza p && p.isVegetarian()) {
				res++;
			}
		}
		return res;
	}
	
	
	// is this the ugliest method to ever exist?
	public static ArrayList<MenuItem> parseOrders(String filePath) {
		// used to read through file
		String line;
		// empty arraylist to which items will be appended
		ArrayList<MenuItem> res = new ArrayList<>();
		
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			br.readLine(); // skip headers
			
			// declare line as the act of br.readLine()
			while ((line = br.readLine()) != null) {
				// empty toppings set
				Set<Topping> toppings = new HashSet<>();
				
				// split file 
				String[] fields = line.split(",");
				
				
				String name = fields[0];
				String price = fields[1];
				
				// go from after price column onwards and add all toppings 
				for (int i = 2; i < fields.length; i++) {
					
					// make each input into a new topping (toUpperCase() not necessary strictly
					// but good as a failsafe
					Topping t = Topping.valueOf(fields[i].toUpperCase());
					
					// not sure if this check is necessary - had it in mind for if ever a column was empty 
					// but the column to its right had another topping. adding null to the set would increase
					// price by 50p unfairly
					if (t != null) {
						toppings.add(t);
					}
				}
				
				// parse price from price column 
				double nPrice = Double.parseDouble(price);
				
				
				// use MenuItem constructor if item isn't a pizza. check with lower case in case of 
				// capitals not being used in csv
				if ((!name.toLowerCase().contains("pizza"))) {
					res.add(new MenuItem(name, nPrice));
				} else {
					// use Pizza constructor
					// passing in price for pizza's int constructor, must be cast
					// i'm using the pizza(int, Set<Topping> constructor because it saves me 
					// another if statement to check if toppings.size() == 0
					res.add(new Pizza((int) nPrice, toppings));
				}
			}
		} catch (IOException | IllegalArgumentException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	
}
