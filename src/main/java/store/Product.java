package store;

import java.util.Date;

/**
 * A product that is sold at a store
 */
public class Product {
	public final Ware ware;

	protected float cost;
	protected Date expirationDate;
	protected int size = 1;

	/**
	 * create a product
	 * 
	 * @param ware the type of the product
	 */
	public Product(Ware ware) {
		this.ware = ware;
	}

	/**
	 * @return the size of the product
	 */
	public int getSize() {
		return this.size;
	}

	@Override
	public String toString() {
		return this.ware.toString();
	}
}
