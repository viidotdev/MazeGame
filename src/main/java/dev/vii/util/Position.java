package dev.vii.util;

public class Position {
	public int x;
	public int y;

	public Position(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public void move(Direction direction) {
		x += direction.x;
		y += direction.y;
	}

	public Position relative(Direction direction) {
		return new Position(x + direction.x, y + direction.y);
	}

	public boolean equals(Position other) {
		return x == other.x && y == other.y;
	}

}
