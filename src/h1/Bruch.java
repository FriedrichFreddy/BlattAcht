package h1;

public class Bruch {
	public int zaehler;
	public int nenner;
	
	public Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}
	
	private int ggt(int x, int y) {
		x = Math.abs(x);
		y = Math.abs(y);
		
		while (y != 0) {
			int r = y;
			y = x % y;
			x = r;
		}
		return x;
	}
	
	public void shorten() {
		int k = ggt(zaehler, nenner);
		zaehler = zaehler / k;
		nenner = nenner / k;
	}
	
	public boolean hasSameValueAs(Bruch b) {
		int p = zaehler * b.nenner;
		int pp = b.zaehler * nenner;
		if (p == pp) return true;
		return false;
	}
}
