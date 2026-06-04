package org.example;

import java.util.Stack;

class UndoableStringBuilder {
    private char[] value;
    private int count;
    private Stack<Snapshot> history;

    public UndoableStringBuilder() {
        value = new char[16];
        count = 0;
        history = new Stack<>();
    }

    private void saveSnapshot() {
        history.push(new Snapshot(value, count));
    }

    public UndoableStringBuilder append(String str) {
        saveSnapshot();

        if (count + str.length() > value.length) {
            char[] newChars = new char[value.length * 2];
            System.arraycopy(value, 0, newChars, 0, count);
            value = newChars;
        }

        for (int i = 0; i < str.length(); i++) {
            value[count + i] = str.charAt(i);
        }
        count += str.length();

        return this;
    }

    public boolean undo() {
        if (history.isEmpty()) {
            return false;
        }

        Snapshot snapshot = history.pop();
        value = snapshot.getValue();
        count = snapshot.getCount();
        return true;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}
