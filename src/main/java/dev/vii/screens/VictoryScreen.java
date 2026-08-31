package dev.vii.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import dev.vii.Maze;
import dev.vii.renderer.Renderer;
import dev.vii.util.Timer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public class VictoryScreen extends ScreenAdapter {
	public static final VictoryScreen Instance = new VictoryScreen();

	private final Texture WIN = new Texture("assets/win.png");
	private final String[] STRIPE = new String[]{
			"\u0004".repeat(31).concat("\u101B"),
			"\u0003".repeat(31).concat("\u000F"),
			"\u0005".repeat(31).concat("\u111B")
	};
	private final Renderer renderer = Renderer.Instance;
	private final InputAdapter inputAdapter;

	private String username = "";

	public VictoryScreen() {
		inputAdapter = new InputAdapter() {
			@Override
			public boolean keyDown(int keycode) {
				switch (keycode) {
					case Input.Keys.ESCAPE -> Maze.Instance.setScreen(MenuScreen.Instance);
					case Input.Keys.ENTER -> {
						save();
						Maze.Instance.setScreen(MenuScreen.Instance);
					}
					default -> {
						if (keycode >= Input.Keys.A && keycode <= Input.Keys.Z) {
							username = username.concat(Input.Keys.toString(keycode));
						}
						if (keycode == Input.Keys.SPACE) username = username.concat(" ");
						if (keycode == Input.Keys.BACKSPACE && !username.isEmpty()) username = username.substring(0, username.length() - 1);
					}
				}
				return true;
			}
		};
	}

	private void save() {
		if (username.isEmpty()) username = "???";
		try {
			Files.writeString(
					Maze.SAVE_FILE_PATH,
					"%s\t%d%n".formatted(username, Timer.getElapsedTime()),
					StandardOpenOption.CREATE, StandardOpenOption.APPEND
			);
		} catch (IOException ignored) {}
	}

	@Override
	public void show() {
		Gdx.input.setInputProcessor(inputAdapter);
		username = "";
	}

	@Override
	public void render(float delta) {
		renderer.queueRender(this::renderWin);
		renderer.queueRender(this::renderTime);
		renderer.queueRender(this::renderInput);

	}

	private void renderWin(Batch batch) {
		batch.draw(WIN,
				(renderer.display_width - WIN.getWidth()) / 2f,
				(renderer.display_height * 1.5f - WIN.getHeight()) / 2f,
				WIN.getWidth(),
				WIN.getHeight()
		);
	}

	private void renderTime(Batch batch) {
		int x = 8;
		int y = renderer.display_height / 2;
		for (int j = 0; j < STRIPE.length; j++)
			Renderer.Instance.renderText(STRIPE[j], x, y - 8 * (j + 1), false);
		Renderer.Instance.renderText("\u000B Time: ".concat(Timer.getFormattedTime()), x, y - 16, true);
	}

	private void renderInput(Batch batch) {
		int x = 8;
		int y = renderer.display_height / 2 - 40;
		Renderer.Instance.renderText("\u000B Enter name: ".concat(username), x, y, false);
	}

	@Override
	public void dispose() {
		WIN.dispose();
	}

}
