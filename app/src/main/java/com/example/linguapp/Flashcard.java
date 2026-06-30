package com.example.linguapp;

/**
 * Modelo simple de una tarjeta de memoria (flashcard).
 * No tiene conexión a base de datos: los datos se generan en memoria como ejemplo.
 */
public class Flashcard {

    public static final int DIFFICULTY_EASY = 0;
    public static final int DIFFICULTY_MEDIUM = 1;
    public static final int DIFFICULTY_HARD = 2;

    private final String word;
    private final String translation;
    private final String category;
    private final int difficulty;

    public Flashcard(String word, String translation, String category, int difficulty) {
        this.word = word;
        this.translation = translation;
        this.category = category;
        this.difficulty = difficulty;
    }

    public String getWord() {
        return word;
    }

    public String getTranslation() {
        return translation;
    }

    public String getCategory() {
        return category;
    }

    public int getDifficulty() {
        return difficulty;
    }
}
