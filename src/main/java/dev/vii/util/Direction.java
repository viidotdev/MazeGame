package dev.vii.util;

public enum Direction {
	UP (0, 1),
	DOWN (0, -1),
	LEFT (-1, 0),
	RIGHT (1, 0);

	public final int x, y;
	Direction(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public Direction opposite() {
		return switch (this) {
			case UP -> DOWN;
			case DOWN -> UP;
			case LEFT -> RIGHT;
			case RIGHT -> LEFT;
		};
	}

	public Direction rotateLeft() {
		return switch (this) {
			case UP -> LEFT;
			case LEFT -> DOWN;
			case DOWN -> RIGHT;
			case RIGHT -> UP;
		};
	}

	public Direction rotateRight() {
		return switch (this) {
			case UP -> RIGHT;
			case RIGHT -> DOWN;
			case DOWN -> LEFT;
			case LEFT -> UP;
		};
	}

}
