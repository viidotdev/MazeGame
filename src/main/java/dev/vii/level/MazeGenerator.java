package dev.vii.level;

import dev.vii.renderer.Sprite;

import java.util.Random;

// Here be dragons!
public class MazeGenerator {

	private static final int WIDTH = 19;
	private static final int HEIGHT = 13;

	private final int[][] maze;
	private final int[] deadCell;
	private static final int X = (WIDTH - 1) / 2;
	private static final int Y = (HEIGHT - 1) / 2;

	public MazeGenerator() {
		maze = new int[Y][X];
		for (int y = 0; y < maze.length; y++) {
			maze[y][0] = 3;
			for (int x = 1; x < maze[y].length; x++)
				maze[y][x] = 2;
		}
		deadCell = new int[]{Y - 1, X - 1};
		// v < <
		// v < <
		// x < <
	}

	public void shuffle() {
		var y = deadCell[0];
		var x = deadCell[1];
		Random random = new Random(System.nanoTime());
		for (int i = 0; i < 1000; i++) {
			var d = (int) (random.nextFloat() * 4);
			if (d == 0 && x == X - 1) d = 2;
			if (d == 1 && y == 0) d = 3;
			if (d == 2 && x == 0) d = 0;
			if (d == 3 && y == Y - 1) d = 1;
			maze[y][x] = d;
			switch (d) {
				case 0 -> x++;
				case 1 -> y--;
				case 2 -> x--;
				case 3 -> y++;
			}
		}
		deadCell[0] = y;
		deadCell[1] = x;
	}

	public Sprite[][] build() {
		var bitmap = new boolean[HEIGHT][WIDTH];
		var tilemap = new Sprite[HEIGHT][WIDTH];

		// init
		for (int y = 0; y < HEIGHT; y++) {
			for (int x = 0; x < WIDTH; x++) {
				bitmap[y][x] = true;
				tilemap[y][x] = Sprite.WALL_ALL;
			}
		}

		// update bitmap
		for (int y = 0; y < Y; y++) {
			for (int x = 0; x < X; x++) {
				var dx = x * 2 + 1;
				var dy = y * 2 + 1;
				bitmap[dy][dx] = false;
				switch (maze[y][x]) {
					case 0 -> bitmap[dy    ][dx + 1] = false;
					case 1 -> bitmap[dy - 1][dx    ] = false;
					case 2 -> bitmap[dy    ][dx - 1] = false;
					case 3 -> bitmap[dy + 1][dx    ] = false;
				}
			}
		}

		// update tilemap
		for (int y = 0; y < HEIGHT; y++) {
			for (int x = 0; x < WIDTH; x++) {
				if (!bitmap[y][x]) {
					tilemap[y][x] = Sprite.FLOOR;
					continue;
				}
				int type = 0;
				if (isWall(x + 1, y, bitmap)) type |= 1;
				if (isWall(x, y - 1, bitmap)) type |= 2;
				if (isWall(x - 1, y, bitmap)) type |= 4;
				if (isWall(x, y + 1, bitmap)) type |= 8;
				switch (type) {
					case 0 -> tilemap[y][x] = Sprite.WALL_SINGLE;
					case 1, 5, 4 -> tilemap[y][x] = Sprite.WALL_HORIZONTAL;
					case 2, 10, 8 -> tilemap[y][x] = Sprite.WALL_VERTICAL;
					case 3 -> tilemap[y][x] = Sprite.CORNER_TOP_LEFT;
					case 6 -> tilemap[y][x] = Sprite.CORNER_TOP_RIGHT;
					case 7 -> tilemap[y][x] = Sprite.JUNCTION_BOTTOM;
					case 9 -> tilemap[y][x] = Sprite.CORNER_BOTTOM_LEFT;
					case 11 -> tilemap[y][x] = Sprite.JUNCTION_RIGHT;
					case 12 -> tilemap[y][x] = Sprite.CORNER_BOTTOM_RIGHT;
					case 13 -> tilemap[y][x] = Sprite.JUNCTION_TOP;
					case 14 -> tilemap[y][x] = Sprite.JUNCTION_LEFT;
					case 15 -> tilemap[y][x] = Sprite.WALL_ALL;
				}
			}
		}

		return tilemap;
	}

	private boolean isWall(int x, int y, boolean[][] bitmap) {
		if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) return false;
		return bitmap[y][x];
	}

}
