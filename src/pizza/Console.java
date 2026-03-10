package pizza;

public class Console {
	public static void p(String val) {
		System.out.println(val);
	}
	
	public static void pf(String val, Object... o) {
		System.out.printf(val, o);
	}
}
