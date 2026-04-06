package store;

import java.util.HashSet;

/**
 * Base class for all buldings
 */
public abstract class Building {
	protected HashSet<Worker> workers = new HashSet<>();

	protected Building() {

	}

	/**
	 * creates a building with x normal workers
	 */
	protected Building(int workerCount) {
		for (int i = 0; i < workerCount; i++) {
			this.workers.add(new Worker());
		}
	}

	/**
	 * @return amount of workers in this building
	 */
	public int getWorkerCount() {
		return this.workers.size();
	}

	/**
	 * @return the total amount of products that are in this building
	 */
	public abstract int getTotalProducts();
}
