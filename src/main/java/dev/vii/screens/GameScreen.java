package dev.vii.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.g2d.Batch;
import dev.vii.objects.GameObject;
import dev.vii.renderer.Sprite;
import dev.vii.util.Direction;
import dev.vii.Maze;
import dev.vii.util.Timer;
import dev.vii.level.Level;
import dev.vii.objects.Player;
import dev.vii.renderer.Renderer;

import java.sql.Time;

public class GameScreen extends ScreenAdapter {
	public static final GameScreen Instance = new GameScreen();

	private final Renderer renderer = Renderer.Instance;
	private final InputAdapter inputAdapter;
	private final Level level;
	private final Player player;
	private final GameObject key;
	private final GameObject chest;

	public GameScreen() {
		inputAdapter = new InputAdapter() {
			@Override
			public boolean keyDown(int keycode) {
				switch (keycode) {
					case Input.Keys.UP -> player.move(Direction.UP);
					case Input.Keys.DOWN -> player.move(Direction.DOWN);
					case Input.Keys.LEFT -> player.move(Direction.LEFT);
					case Input.Keys.RIGHT -> player.move(Direction.RIGHT);
//					case Input.Keys.SPACE -> {}
//					case Input.Keys.ENTER -> {}
					case Input.Keys.ESCAPE -> { // abort
						Timer.reset();
						Maze.Instance.setScreen(MenuScreen.Instance);
					}
				}
				return true;
			}
		};
		level = Level.Instance;
		player = new Player();
		key = new GameObject() {
			@Override protected Sprite getSprite() { return Sprite.KEY; }
		};
		chest = new GameObject() {
			@Override protected Sprite getSprite() { return Sprite.CHEST; }
		};
	}

	@Override
	public void show() {
		Gdx.input.setInputProcessor(inputAdapter);
		level.shuffle();
		player.reset();
		key.reset();
		chest.reset();
		Timer.start();
	}

	@Override
	public void render(float delta) {
		renderer.queueRender(this::renderBorder);
		renderer.queueRender(level::render);
		renderer.queueRender(chest::render);
		if (!player.hasKey()) renderer.queueRender(key::render);
		renderer.queueRender(player::render);
		renderer.queueRender(this::renderTimer);

		if (player.getPosition().equals(key.getPosition())) {
			player.grantKey(true);
		}

		if (player.getPosition().equals(chest.getPosition()) && player.hasKey()) {
			Timer.stop();
			Maze.Instance.setScreen(VictoryScreen.Instance);
		}
	}

	public void renderBorder(Batch batch) {
		for (int x = 1; x < 39; x++) {
			Renderer.Instance.renderChar('\u0013', x * 8, 0, false);
			Renderer.Instance.renderChar('\u0013', x * 8, 2 * 8, false);
			Renderer.Instance.renderChar('\u0013', x * 8, 29 * 8, false);
		}
		for (int y = 1; y < 29; y++) {
			Renderer.Instance.renderChar('\u0012', 0, y * 8, false);
			Renderer.Instance.renderChar('\u0012', 39 * 8, y * 8, false);
		}
		Renderer.Instance.renderChar('\u0019', 0, 29*8, false);
		Renderer.Instance.renderChar('\u1119', 39*8, 0, false);
		Renderer.Instance.renderChar('\u1018', 39*8, 29*8, false);
		Renderer.Instance.renderChar('\u0118', 0, 0, false);

		Renderer.Instance.renderChar('\u0017', 0, 2*8, false);
		Renderer.Instance.renderChar('\u0016', 39*8, 2*8, false);
	}

	public void renderTimer(Batch batch) {
		Renderer.Instance.renderText("Time: " + Timer.getFormattedTime(), 16, 8, false);
	}

}
