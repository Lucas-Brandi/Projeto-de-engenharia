package com.saude;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.TableCellEditor;

public class ButtonEditor extends DefaultCellEditor {

    protected JButton button;
    private String label;
    private boolean clicked;
    private int row;
    private ActionListener action;

    public ButtonEditor(JCheckBox checkBox, ActionListener action) {
        super(checkBox);
        this.action = action;

        button = new JButton();
        button.setOpaque(true);

        button.addActionListener(e -> fireEditingStopped());
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table, Object value, boolean isSelected, int row, int column) {

        this.row = row;
        this.label = (value == null ? "" : value.toString());
        button.setText(label);
        clicked = true;

        return button;
    }

    @Override
    public Object getCellEditorValue() {
        if (clicked && action != null) {
            action.actionPerformed(new ActionEvent(button, ActionEvent.ACTION_PERFORMED, "" + row));
        }
        clicked = false;
        return label;
    }

    @Override
    public boolean stopCellEditing() {
        clicked = false;
        return super.stopCellEditing();
    }
}
