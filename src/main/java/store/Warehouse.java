package store;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NoSuchElementException;

/**
 * a warehouse that holds products for a store to get deliverd
 */
public class Warehouse extends Building {
	private HashMap<Ware, ArrayDeque<Product>> storage = new HashMap<>();

	/**
	 * create a warehouse with 10 workers
	 */
	public Warehouse() {
		super(10);
	}

	/**
	 * add a new wear to stock
	 * 
	 * @param ware
	 * @throws IllegalArgumentException
	 */
	public void addWare(Ware ware) {
		if (this.stocksWare(ware))
			throw new IllegalArgumentException("ware is already being stocked");

		this.storage.put(ware, new ArrayDeque<>());
	}

	/**
	 * removes a ware that has zero stock
	 * 
	 * @param ware
	 * @throws IllegalStateException
	 * @throws NoSuchElementException
	 */
	public void removeWare(Ware ware) {
		this.validateStocks(ware);
		if (this.remainingStock(ware) > 0)
			throw new IllegalStateException("cannot remove a ware that still has stock");

		this.storage.remove(ware);
	}

	/**
	 * if the given product is in stock
	 * 
	 * @param ware
	 * @return if there is stock
	 * @throws NoSuchElementException
	 */
	public boolean inStock(Ware ware) {
		this.validateStocks(ware);
		return this.remainingStock(ware) > 0;
	}

	/**
	 * @param ware the ware to check
	 * @return how many are remaining in stock
	 * @throws NoSuchElementException
	 */
	public int remainingStock(Ware ware) {
		this.validateStocks(ware);
		return this.storage.get(ware).size();
	}

	/**
	 * if this warehouse stock the given ware
	 *
	 * @param ware the ware to check
	 * @return if this warehouse stocks given ware
	 */
	public boolean stocksWare(Ware ware) {
		return this.storage.containsKey(ware);
	}

	@Override
	public int getTotalProducts() {
		return this.storage.values().stream().mapToInt(ArrayDeque::size).sum();
	}

	/**
	 * internal method to throw an error if the warehouse does not stock an item
	 * 
	 * @param ware the ware to validate
	 * @throws NoSuchElementException
	 */
	private void validateStocks(Ware ware) {
		if (!this.stocksWare(ware))
			throw new NoSuchElementException("Warehouse does not stock this ware");
	}

}
