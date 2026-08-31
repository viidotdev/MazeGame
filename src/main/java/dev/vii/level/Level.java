package dev.vii.level;

import com.badlogic.gdx.graphics.g2d.Batch;
import dev.vii.util.Position;
import dev.vii.renderer.Sprite;
import dev.vii.renderer.Renderer;

import java.util.Random;

public class Level {
	public static final Level Instance = new Level();

	static final int WIDTH = 19;
	static final int HEIGHT = 13;
	Sprite[][] tiles;
	MazeGenerator generator;

	private Level() {
		generator = new MazeGenerator();
		tiles = generator.build();
	}

	public void shuffle() {
		generator.shuffle();
		tiles = generator.build();
	}

	public void render(Batch batch) {
		for (int x = 0; x < WIDTH; x++)
			for (int y = 0; y < HEIGHT; y++)
				renderTile(x, y);
	}

	private void renderTile(int x, int y) {
		var sprite = tiles[y][x];
		var screenX = x * 16 + 8;
		var screenY = y * 16 + 32 - 8;
		Renderer.Instance.renderSprite(sprite, screenX, screenY);
	}

	public boolean canMove(Position position) {
		return canMove(position.x, position.y);
	}

	public boolean canMove(int x, int y) {
		if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) return false;
		return tiles[y][x] == Sprite.FLOOR;
	}

	public Position randomFloor() {
		int x, y;
		Random random = new Random(System.nanoTime());
		do {
			x = (int) (random.nextFloat() * WIDTH);
			y = (int) (random.nextFloat() * HEIGHT);
		} while (!canMove(x, y));
		return new Position(x, y);
	}

}
