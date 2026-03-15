package com.example.fasttyping.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages and persists the player's story mode progress.
 *
 * <p>Progress is stored in a plain text file as a string of 0s and 1s,
 * where each character represents a level: {@code 0} = not completed,
 * {@code 1} = completed. Example: {@code 01100}</p>
 *
 * <p>On first run, a default progress file is created with all levels set to 0.</p>
 *
 * @author Santiago
 * @version 1.0
 */
public class ProgressManager {

    /** In-memory list representing level completion status. */
    private List<Integer> progress;

    /** Path to the plain text file where progress is saved. */
    private final String FILE_PATH = "src/progress/progress.txt";

    /**
     * Constructs a ProgressManager and loads the player's saved progress.
     * If no save file exists, creates a default one with all levels incomplete.
     */
    public ProgressManager() {
        progress = new ArrayList<>();
        loadProgress();
    }

    /**
     * Reads the progress file and populates the {@link #progress} list.
     * If the file does not exist, calls {@link #createDefaultProgress()}.
     */
    private void loadProgress() {
        try {
            File file = new File(FILE_PATH);

            if (!file.exists()) {
                createDefaultProgress();
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();

            for (char c : line.toCharArray()) {
                progress.add(Character.getNumericValue(c));
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates a default progress file with 5 levels all set to 0.
     * Called when no save file is found.
     */
    private void createDefaultProgress() {
        progress.clear();
        for (int i = 0; i < 5; i++) {
            progress.add(0);
        }
        saveProgress();
    }

    /**
     * Marks a level as completed and saves the updated progress to file.
     *
     * @param level the 0-based index of the level to mark as completed
     */
    public void completeLevel(int level) {
        if (level < progress.size()) {
            progress.set(level, 1);
            saveProgress();
        }
    }

    /**
     * Checks whether a given level is unlocked for the player.
     * Level 0 is always unlocked. All other levels require
     * the previous level to be completed.
     *
     * @param level the 0-based level index to check
     * @return {@code true} if the level is unlocked, {@code false} otherwise
     */
    public boolean isLevelUnlocked(int level) {
        if (level == 0) return true;
        return progress.get(level - 1) == 1;
    }

    /**
     * Writes the current progress list to the save file as a string of 0s and 1s.
     */
    private void saveProgress() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH));
            for (int p : progress) {
                writer.write(String.valueOf(p));
            }
            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
