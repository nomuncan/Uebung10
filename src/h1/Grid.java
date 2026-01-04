package h1;

public class Grid {
	Cell gridArray[][];
	int gridRows;
	int gridCols;
	
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		this.gridArray = new Cell[gridRows][gridCols];
		this.gridRows = gridRows;
		this.gridCols = gridCols;
		for (int i = 0; i < gridRows; i++) {
			for (int j = 0; j < gridCols; j++) {
				gridArray[i][j] = new Cell(i, j);
			}
		}
		for (Cell cell : cells) {
			int row = cell.getIndexRow();
			int col = cell.getIndexCol();
			if (row >= 0 && row < gridRows && col >= 0 && col < gridCols) {
				gridArray[row][col].setAlive(true);
			}
		}
		for (int i = 0; i < gridRows; i++) {
			for (int j = 0; j < gridCols; j++) {
				gridArray[i][j].countLivingNeighbors(getGridArray());
			}
		}
	}
	public int getGridRows() {
		return gridRows;
	}

	public void setGridRows(int gridRows) {
		this.gridRows = gridRows;
	}

	public int getGridCols() {
		return gridCols;
	}

	public void setGridCols(int gridCols) {
		this.gridCols = gridCols;
	}

	public Cell[][] getGridArray() {
		return gridArray;
	}

	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}

	public void computeNextGen() {
		for (int i = 0; i < getGridRows(); i++) {
			for (int j = 0; j < getGridCols(); j++) {
				gridArray[i][j].setAlive(gridArray[i][j].isAliveNextGen());
			}
		}

		for (int i = 0; i < gridRows; i++) {
			for (int j = 0; j < gridCols; j++) {
				gridArray[i][j].countLivingNeighbors(gridArray);
			}
		}
	}

	public void computeGeneration(int n) {
		for (int i = 0; i < n; i++) {
			computeNextGen();
		}
	}
}

