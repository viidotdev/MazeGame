package dev.vii.screens;

import com.badlogic.gdx.graphics.g2d.Batch;
import dev.vii.renderer.Renderer;

public class MenuWidget {
	private final String[] SELECT = new String[]{
			"\u0004".repeat(15).concat("\u101B"),
			"\u0003".repeat(15).concat("\u000F"),
			"\u0005".repeat(15).concat("\u111B")
	};

	private final MenuItem[] items;
	private int selectedItem;
	private final int x;
	private final int y;

	public MenuWidget(MenuItem[] items, int x, int y) {
		this.items = items;
		this.selectedItem = 0;
		this.x = x;
		this.y = y;
	}

	public void selectionUp() {
		if (selectedItem > 0)
			selectedItem--;
	}

	public void selectionDown() {
		if (selectedItem < items.length - 1)
			selectedItem++;
	}

	public void select() {
		items[selectedItem].action().run();
	}

	public void render(Batch batch) {
		for (int i = 0; i < items.length; i++) {
			if (i == selectedItem) {
				for (int j = 0; j < SELECT.length; j++)
					Renderer.Instance.renderText(SELECT[j], x, y - 8 * (2 * i + j + 1), false);
				Renderer.Instance.renderText("\u000B ".concat(items[i].label()), x, y - 8 * (2 * i + 2), true);
			} else {
				Renderer.Instance.renderText("\u000B".concat(items[i].label()), x, y - 8 * (2 * i + 2), false);
			}
		}
	}

	public record MenuItem(String label, Runnable action) {
	}
}
