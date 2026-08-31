package dev.vii.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import dev.vii.Maze;
import dev.vii.renderer.Renderer;

public class MenuScreen extends ScreenAdapter {
	public static final MenuScreen Instance = new MenuScreen();

	private final Texture LOGO = new Texture("assets/logo.png");
	private final Renderer renderer = Renderer.Instance;
	private final MenuWidget menuWidget;
	InputAdapter inputAdapter;

	public MenuScreen() {
		menuWidget = new MenuWidget(new MenuWidget.MenuItem[]{
				new MenuWidget.MenuItem("Play", () -> {
					Maze.Instance.setScreen(GameScreen.Instance);
				}),
				new MenuWidget.MenuItem("Stats", () -> {
					Maze.Instance.setScreen(StatsScreen.Instance);
				}),
				new MenuWidget.MenuItem("Exit", () -> Gdx.app.exit())
		}, 8, renderer.display_height / 2);

		inputAdapter = new InputAdapter() {
			@Override
			public boolean keyDown(int keycode) {
				switch (keycode) {
					case Input.Keys.UP -> menuWidget.selectionUp();
					case Input.Keys.DOWN -> menuWidget.selectionDown();
					case Input.Keys.RIGHT, Input.Keys.SPACE, Input.Keys.ENTER -> menuWidget.select();
					case Input.Keys.ESCAPE -> Gdx.app.exit();
				}
				return true;
			}
		};
	}


	@Override
	public void show() {
		Gdx.input.setInputProcessor(inputAdapter);
	}

	@Override
	public void render(float delta) {
		renderer.queueRender(this::renderLogo);
		renderer.queueRender(menuWidget::render);
	}

	private void renderLogo(Batch batch) {
		batch.draw(LOGO,
				(renderer.display_width - LOGO.getWidth()) / 2f,
				(renderer.display_height * 1.5f - LOGO.getHeight()) / 2f,
				LOGO.getWidth(),
				LOGO.getHeight()
		);
	}

	@Override
	public void dispose() {
		LOGO.dispose();
	}

}
