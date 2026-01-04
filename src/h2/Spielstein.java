package h2;

public class Spielstein {

	int currentRow;
	int currentCol;
	Spielbrett brett;

	public int getCurrentRow() {
		return currentRow;
	}

	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public Spielbrett getBrett() {
		return brett;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}

	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.currentRow = indexRow;
		this.currentCol = indexCol;
		this.brett = brett;
	}

	private boolean movesOut() {

		Feld currentFeld = brett.getBrett()[currentRow][currentCol];
		char direction = currentFeld.getDirection();

		if (direction == 'U' && currentRow == 0) {
			return true;
		} else if (direction == 'D' && currentRow == brett.getDim() - 1) {
			return true;
		} else if (direction == 'L' && currentCol == 0) {
			return true;
		} else if (direction == 'R' && currentCol == brett.getDim() - 1) {
			return true;
		}
		return false;
	}

	public void go(int n) {

		for (int i = 0; i < n; i++) {
			if (movesOut()) {
				return;
			}
			Feld currentFeld = brett.getBrett()[currentRow][currentCol];

			if (currentFeld.isBoese()) {
				return;
			}
			char direction = currentFeld.getDirection();

			if (direction == 'U' && currentRow > 0) {
				currentRow = currentRow - 1;
			} else if (direction == 'D' && currentRow < brett.getDim() - 1) {
				currentRow = currentRow + 1;
			} else if (direction == 'L' && currentCol > 0) {
				currentCol = currentCol - 1;
			} else if (direction == 'R' && currentCol < brett.getDim() - 1) {
				currentCol = currentCol + 1;
			}

		}
	}
}
