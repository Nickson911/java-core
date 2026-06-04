package org.example;

public class Main {
    public static void main(String[] args) {
        UndoableStringBuilder sb = new UndoableStringBuilder();

        sb.append("Привет");
        System.out.println(sb);

        sb.append(", мир!");
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);

        sb.undo();
    }
}