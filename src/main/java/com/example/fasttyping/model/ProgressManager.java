package com.example.fasttyping.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProgressManager {

    private List<Integer> progress;
    private final String FILE_PATH = "src/progress/progress.txt"; /** root for the archive that contains the current progress of a player, it will look like 00000, each zerrow represents a lvel, when 0 is not passed, when 1, level is completed*/

    public ProgressManager() {
        progress = new ArrayList<>(); /** when an instance gets to be created by the controller, progressManager will create an array to load player progress*/
        loadProgress();
    }

    private void loadProgress() {
        try {

            File file = new File(FILE_PATH); /** looks for the save file in /progress */

            if (!file.exists()) {
                createDefaultProgress();
                return;
            } /** if the file does not exist, it will create one with default progress 00000*/

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();

            for (char c : line.toCharArray()) {
                progress.add(Character.getNumericValue(c));
            }

            reader.close(); /** it will loop upon the string obtained form the plain text, making it an array it goes like 00001 to [0,0,0,0,1]*/

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createDefaultProgress() {
        progress.clear(); /** kills the progress array */

        for (int i = 0; i < 5; i++) {
            progress.add(0);
        } /** to the progress array it adds 5 zerrow */

        saveProgress();
    }

    public void completeLevel(int level) {

        if (level < progress.size()) {
            progress.set(level, 1);
            saveProgress();
        } /** saves on the array whenever the payer completes a level*/

    }

    public boolean isLevelUnlocked(int level) {

        if (level == 0) return true;

        return progress.get(level - 1) == 1;
    } /** it verifies that user only play the levels he unlocked*/

    private void saveProgress() { /** It only saves the level progress on the plain text =) */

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