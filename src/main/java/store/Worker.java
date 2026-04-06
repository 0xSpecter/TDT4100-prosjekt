package store;

import java.util.HashSet;
import java.util.NoSuchElementException;

/**
 * A worker that can hold and transport items, a normal worker has 2 hands
 */
public class Worker {
	protected HashSet<Product> hands = new HashSet<>();
	protected int handCount = 2;

	/**
	 * initializa a basic Worker
	 */
	public Worker() {
	}

	/**
	 * initialize a worker with given Hands
	 * 
	 * @param handCount amount of hands this worker has
	 */
	public Worker(int handCount) {
		this.handCount = handCount;
	}

	/**
	 * Gives this Worker a {@link Product} to hold.
	 *
	 * @param product the {@link Product} to give to this Worker
	 * @throws IllegalStateException if the worker does not have enough free hands,
	 *                               or if the product is too large for the worker's
	 *                               total hand count
	 */
	public void giveProduct(Product product) {
		if (!this.canHold(product)) {
			throw new IllegalStateException("Worker cannot hold item");
		}
		this.hands.add(product);
	}

	/**
	 * Removes given object product from this Worker
	 *
	 * @param product the Product to take
	 *
	 * @throws NoSuchElementException if this worker is not holding the Product
	 */
	public void removeProduct(Product product) {
		if (!this.holdingProduct(product)) {
			throw new NoSuchElementException(
					"This worker does not have the product that is being taken away");
		}
		this.hands.remove(product);
	}

	/**
	 * Take all products this worker is holding, this leaves the worker empty handed
	 *
	 * @return An array of all products this worker was holding
	 */
	public Product[] takeProducts() {
		Product[] products = this.hands.toArray(new Product[0]);
		this.hands.clear();
		return products;
	}

	/**
	 * @return If this worker is holding the given product
	 */
	public boolean holdingProduct(Product product) {
		return this.hands.contains(product);
	}

	/**
	 * If this worker can hold the {@link Product}
	 * 
	 * @param product the product to check
	 *
	 * @return if this worker can hold the product
	 */
	public boolean canHold(Product product) {
		return this.getFreeHands() >= product.getSize();
	}

	/**
	 * @return amount of free hands this worker has available
	 */
	public int getFreeHands() {
		return this.handCount - this.hands.stream().mapToInt(Product::getSize).sum();
	}

	/**
	 * @return total amount of hands this worker has
	 */
	public int getHands() {
		return this.handCount;
	}

	@Override
	public String toString() {
		return "Worker carrying: " + this.hands.toString();
	}
}
