package dev.vii.renderer;

public enum Sprite {

	PLAYER_DOWN(0, 0),
	PLAYER_RIGHT(1, 0),
	PLAYER_LEFT(2, 0),
	PLAYER_UP(3, 0),
	KEY(0, 1),
	CHEST(1, 1),

	EMPTY(0, 2),
	FLOOR(1, 2),
	WALL_SINGLE(2, 2),
	WALL_ALL(3, 2),
	WALL_HORIZONTAL(4, 2),
	WALL_VERTICAL(5, 2),

	CORNER_TOP_LEFT(0, 3),
	CORNER_TOP_RIGHT(1, 3),
	CORNER_BOTTOM_LEFT(2, 3),
	CORNER_BOTTOM_RIGHT(3, 3),
	JUNCTION_TOP(4, 3),
	JUNCTION_BOTTOM(5, 3),
	JUNCTION_LEFT(6, 3),
	JUNCTION_RIGHT(7, 3);

	public final int x;
	public final int y;
	Sprite(int x, int y) {
		this.x = x;
		this.y = y;
	}



}
