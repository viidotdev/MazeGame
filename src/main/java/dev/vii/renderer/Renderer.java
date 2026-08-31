package dev.vii.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Renderer {
	public static final Renderer Instance = new Renderer();

	private final Texture ASCII;
	private final Texture SPRITES;

	public final int display_width = 40 * 8;
	public final int display_height = 30 * 8;
	private final Batch batch;

	private final Queue<RenderCall> renderQueue;

	private Renderer() {
		ASCII = new Texture("assets/ascii.png");
		SPRITES = new Texture("assets/sprites.png");

		renderQueue = new ArrayBlockingQueue<>(100);
		batch = new SpriteBatch();
		Camera camera = new OrthographicCamera(display_width, display_height);
		batch.setProjectionMatrix(camera.combined.translate(-display_width / 2f, -display_height / 2f, 0));
	}

	public void render() {
		Gdx.gl.glClearColor(20 / 255f, 20 / 255f, 20 / 255f, 1);
		Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);
		batch.begin();
		while (!renderQueue.isEmpty()) {
			try {
				renderQueue.poll().render(batch);
			} catch (Exception ignored) {
			}
		}
		batch.end();
	}

	public void queueRender(RenderCall call) {
		renderQueue.add(call);
	}

	public void renderText(String text, float x, float y, boolean invert) {
		for (int i = 0; i < text.length(); i++)
			renderChar(text.charAt(i), x + i * 8, y, invert);
	}

	public void renderChar(char c, float x, float y, boolean invert) {
		var row = (c & 0xF0) >> 4;
		var col = (c & 0x0F);
		var flipX = (c & 0x1000) != 0;
		var flipY = (c & 0x0100) != 0;
		if (invert) row += 8;
		batch.draw(ASCII, x, y, 8, 8, col * 8, row * 8, 8, 8, flipX, flipY);
	}

	public void renderSprite(Sprite sprite, int x, int y) {
		batch.draw(SPRITES, x, y, 16, 16, sprite.x * 16, sprite.y * 16, 16, 16, false, false);
	}

	public void dispose() {
		ASCII.dispose();
		SPRITES.dispose();
	}

	@FunctionalInterface
	public interface RenderCall {
		void render(Batch batch);
	}
}
