package dev.hephaestus.glowcase.client.undo.action;

import dev.hephaestus.glowcase.client.gui.widget.ingame.text.FormattableMultilineTextField;

public record InsertTextUndoAction(String input, String selected, int cursor, int selectCursor) implements TextUndoAction {
	@Override
	public void undo(FormattableMultilineTextField textField) {
		int targetPos = Math.min(this.cursor, this.selectCursor);
		textField.deleteTextAt(this.input.length(), targetPos);
		if (!this.selected.isEmpty()) textField.insertTextAt(this.selected, targetPos);
	}

	@Override
	public void redo(FormattableMultilineTextField textField) {
		int targetPos = Math.min(this.cursor, this.selectCursor);
		if (!this.selected.isEmpty()) textField.deleteTextAt(this.selected.length(), targetPos);
		textField.insertTextAt(this.input, targetPos);
	}
}
