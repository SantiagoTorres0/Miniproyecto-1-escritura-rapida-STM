package com.example.fasttyping.model;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Loads and provides words for both game modes from plain text files.
 *
 * <p>Manages two data sources:</p>
 * <ul>
 *   <li>{@code wordbank.txt} — full word bank used in Endless Mode</li>
 *   <li>{@code levels.txt} — comma-separated word lists per level for Story Mode</li>
 * </ul>
 *
 * @author Santiago
 * @version 1.0
 */
public class WordLoader {

    /** Full list of words loaded from wordbank.txt. */
    private List<String> wordBank;

    /** List of word lists, one per story level, loaded from levels.txt. */
    private List<List<String>> storyLevels;

    /** Used to pick random words for Endless Mode. */
    private Random random;

    /**
     * Constructs a WordLoader and immediately loads both
     * the word bank and story levels from their respective files.
     */
    public WordLoader() {
        wordBank = new ArrayList<>();
        storyLevels = new ArrayList<>();
        random = new Random();

        loadWordBank();
        loadStoryLevels();
    }

    /**
     * Loads all words from {@code /words/wordbank.txt} into {@link #wordBank}.
     * Each line in the file represents one word.
     */
    private void loadWordBank() {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            getClass().getResourceAsStream("/words/wordbank.txt")
                    )
            );

            String line;
            while ((line = reader.readLine()) != null) {
                wordBank.add(line.trim());
            }
            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads story level words from {@code /words/levels.txt}.
     * Each line represents one level, with words separated by commas.
     * Example line: {@code apple,banana,cherry}
     */
    private void loadStoryLevels() {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            getClass().getResourceAsStream("/words/levels.txt")
                    )
            );

            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split(",");
                List<String> levelWords = new ArrayList<>();
                for (String word : words) {
                    levelWords.add(word.trim());
                }
                storyLevels.add(levelWords);
            }
            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns a random word from the word bank.
     * Used internally — Endless Mode uses {@link #getWordBank()} directly.
     *
     * @return a randomly selected word
     */
    public String getRandomWord() {
        int index = random.nextInt(wordBank.size());
        return wordBank.get(index);
    }

    /**
     * Returns the list of words for a specific story level.
     * Returns an empty list if the level index is out of bounds.
     *
     * @param level the 0-based level index
     * @return list of words for that level
     */
    public List<String> getLevelWords(int level) {
        if (level < storyLevels.size()) {
            return storyLevels.get(level);
        }
        return new ArrayList<>();
    }

    /**
     * Returns the total number of story levels loaded.
     *
     * @return number of levels
     */
    public int getLevelCount() {
        return storyLevels.size();
    }

    /**
     * Returns the full word bank list.
     * Used by {@link EndlessController} to load all words at once.
     *
     * @return full list of words
     */
    public List<String> getWordBank() {
        return wordBank;
    }
}
