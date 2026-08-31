package dev.vii.objects;

import dev.vii.level.Level;
import dev.vii.renderer.Sprite;
import dev.vii.util.Direction;

public class Player extends GameObject {

	private Direction facingDirection = Direction.DOWN;
	private boolean hasKey = false;

	public void move(Direction direction) {
		this.facingDirection = direction;
		if (Level.Instance.canMove(getPosition().relative(direction)))
			getPosition().move(direction);
	}

	@Override
	public void reset() {
		super.reset();
		hasKey = false;
	}

	@Override
	protected Sprite getSprite() {
		return switch (facingDirection) {
			case UP -> Sprite.PLAYER_UP;
			case LEFT -> Sprite.PLAYER_LEFT;
			case RIGHT -> Sprite.PLAYER_RIGHT;
			default -> Sprite.PLAYER_DOWN;
		};
	}

	public void grantKey(boolean hasKey) {
		this.hasKey = hasKey;
	}

	public boolean hasKey() {
		return hasKey;
	}

}
