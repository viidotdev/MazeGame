package dev.vii;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import dev.vii.renderer.Renderer;
import dev.vii.screens.MenuScreen;

import java.nio.file.Path;

public class Maze extends Game {
	public static final Maze Instance = new Maze();
	public static final Path SAVE_FILE_PATH = Path.of("%s/maze_scoreboard.txt".formatted(System.getenv("AppData")));

	@Override
	public void create() {
		setScreen(MenuScreen.Instance);
	}

	@Override
	public void render() {
		if (screen != null) screen.render(Gdx.graphics.getDeltaTime());
		Renderer.Instance.render();
	}

	@Override
	public void dispose() {
		if (screen != null) screen.hide();
		Renderer.Instance.dispose();
	}
}
