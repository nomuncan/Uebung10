package h1;

public class Cell {
	int indexRow;
	int indexCol;
	boolean alive;
	int numLivingNeighbors;
	boolean isAliveNextGen;

	public int getIndexRow() {
		return indexRow;
	}

	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}

	public int getIndexCol() {
		return indexCol;
	}

	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}

	public boolean isAlive() {
		return alive;
	}

	public void setAlive(boolean alive) {
		this.alive = alive;
	}

	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}

	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}

	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}

	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}

	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}

	public Cell(int indexRow, int indexCol) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = false;
	}

	public void countLivingNeighbors(Cell gridArray[][]) {
		int LivingNeighbors = 0;
		for (int i = -1; i <= 1; i++) {
			for (int j = -1; j <= 1; j++) {

				if (i == 0 && j == 0)
					continue;
				int neighborRow = getIndexRow() + i;
				int neighborCol = getIndexCol() + j;

				if (neighborRow >= 0 && neighborRow < gridArray.length && neighborCol >= 0
						&& neighborCol < gridArray[0].length) {
					if (gridArray[neighborRow][neighborCol].isAlive()) {
						LivingNeighbors++;
					}
				}
			}
		}
		setNumLivingNeighbors(LivingNeighbors);
		decideNextStatus();
	}

	private void decideNextStatus() {
		if (isAlive()) {
			setAliveNextGen(getNumLivingNeighbors() == 2 || getNumLivingNeighbors() == 3);
		}
		else {
			setAliveNextGen(getNumLivingNeighbors()== 3);
		}
	}

}
