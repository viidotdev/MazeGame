package dev.vii.objects;

import com.badlogic.gdx.graphics.g2d.Batch;
import dev.vii.level.Level;
import dev.vii.renderer.Renderer;
import dev.vii.renderer.Sprite;
import dev.vii.util.Position;

public class GameObject {

	private Position pos;

	public GameObject(int x, int y) {
		pos = new Position(x, y);
	}

	public GameObject(Position position) {
		pos = position;
	}

	public GameObject() {
		pos = Level.Instance.randomFloor();
	}

	public Position getPosition() {
		return pos;
	}

	public void setPosition(int x, int y) {
		pos.x = x;
		pos.y = y;
	}

	public void reset() {
		pos = Level.Instance.randomFloor();
	}

	public void render(Batch batch) {
		Renderer.Instance.renderSprite(getSprite(), getPosition().x * 16 + 8, getPosition().y * 16 + 32 - 8);
	}

	protected Sprite getSprite() {
		return Sprite.EMPTY;
	}

}
