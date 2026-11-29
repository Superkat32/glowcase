package dev.hephaestus.glowcase.client.undo.action;

import dev.hephaestus.glowcase.client.gui.widget.ingame.text.FormattableMultilineTextField;

import java.util.List;

public record GroupInsertTextUndoAction(List<InsertTextUndoAction> actions) implements TextUndoAction {
	@Override
	public void undo(FormattableMultilineTextField textField) {
		for (InsertTextUndoAction action : this.actions.reversed()) {
			action.undo(textField);
		}
	}

	@Override
	public void redo(FormattableMultilineTextField textField) {
		for (InsertTextUndoAction action : this.actions) {
			action.redo(textField);
		}
	}
}
