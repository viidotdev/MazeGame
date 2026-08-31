package dev.vii.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.g2d.Batch;
import dev.vii.Maze;
import dev.vii.renderer.Renderer;
import dev.vii.util.Timer;

import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StatsScreen extends ScreenAdapter {
	public static final StatsScreen Instance = new StatsScreen();

	private final Renderer renderer = Renderer.Instance;
	InputAdapter inputAdapter;
	List<Score> scores;

	private StatsScreen() {
		inputAdapter = new InputAdapter() {
			@Override
			public boolean keyDown(int keycode) {
				Maze.Instance.setScreen(MenuScreen.Instance);
				return true;
			}
		};

	}

	@Override
	public void show() {
		Gdx.input.setInputProcessor(inputAdapter);
		scores = loadScores();
	}

	private List<Score> loadScores() {
		var scores = new ArrayList<Score>();
		try {
			if (!Files.exists(Maze.SAVE_FILE_PATH))
				Files.createFile(Maze.SAVE_FILE_PATH);
			var lines = Files.readAllLines(Maze.SAVE_FILE_PATH);
			if (!lines.isEmpty()) {
				int i = 10;
				for (var line : lines) {
					if (--i < 0) break;
					var n_t = line.split("\t");
					scores.add(new Score(n_t[0], Long.parseLong(n_t[1])));
				}
				scores.sort(Score.comparator);
			}
		} catch (IOException ignored) {
		}
		return scores;
	}

	@Override
	public void render(float delta) {
		renderer.queueRender(this::renderHeader);
		renderer.queueRender(this::renderScores);
	}

	public void renderHeader(Batch batch) {
		for (int x = 1; x < 39; x++) {
			renderer.renderChar('\u0013', x * 8, 27 * 8, false);
			renderer.renderChar('\u0013', x * 8, 29 * 8, false);
		}
		renderer.renderChar('\u0012', 0, 28 * 8, false);
		renderer.renderText(" TOP SCORES", 8, 28 * 8, false);
		renderer.renderChar('\u0012', 39 * 8, 28 * 8, false);

		renderer.renderChar('\u0019', 0, 29 * 8, false);
		renderer.renderChar('\u1119', 39 * 8, 27 * 8, false);
		renderer.renderChar('\u1018', 39 * 8, 29 * 8, false);
		renderer.renderChar('\u0118', 0, 27 * 8, false);
	}

	public void renderScores(Batch batch) {
		int y = 25 * 8;
		int x = 8;
		for (int i = 0; i < scores.size(); i++) {
			var score = scores.get(i);
			var username = score.username.concat(" ".repeat(16 - score.username.length()));
			var time = Timer.getFormattedTime(score.time);
			var text = "\u000B " + (i + 1) + ". " + username + "\u000B" + time;
			renderer.renderText(text, x, y - 8 * (2 * i), false);
		}
	}

	public record Score(String username, long time) {
		public static Comparator<Score> comparator =
				Comparator.comparingLong(scr -> scr.time);

	}

}
