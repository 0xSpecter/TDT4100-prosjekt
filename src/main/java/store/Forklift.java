package store;

public class Forklift extends Worker {
	public Forklift() {
		super(4);
	}

	@Override
	public String toString() {
		return "Forklift carrying: " + this.hands;
	}
}
