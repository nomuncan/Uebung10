package p1;

public class P1_main {

	public static Betrag summe(Betrag a, Betrag b) {
		Betrag c = new Betrag(a.getEuro() + b.getEuro(), a.getCent() + b.getCent());
		return c;

	}

	public static void main(String[] args) {
		Betrag a = new Betrag(9,60);
		Betrag b = new Betrag(0,1202);
		Betrag c = summe(a,b);
		System.out.println(c.getEuro());
		System.out.println(c.getCent());
		
		
		
	}
}
