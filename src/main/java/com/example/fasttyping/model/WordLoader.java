package com.example.fasttyping.model;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WordLoader { /** Ill use it in order to load words from the plain text atchives to an array*/

    private List<String> wordBank; /**I have to arrays cause my intention is to have two game modes, a story mode and an endless mode */
    private List<List<String>> storyLevels;
    private Random random; /** used to choose random words, used for endless mode" */

    public WordLoader() { /** this constructor has the responsiblitie to create the arrays and read wordbank and levels*/
        wordBank = new ArrayList<>();
        storyLevels = new ArrayList<>();
        random = new Random();

        loadWordBank();
        loadStoryLevels();
    }

    private void loadWordBank() { /** this method uses a preconfigurated process included in java, this will take the information on the txt archives in order to be used in the game, thw while loop is used to be sure that every other line is read and written on the code string */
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

    private void loadStoryLevels() { /** almost the same code as the loadwordbank but this separates the words by comas, each line on the txt is the conjunt of words of the current level, this one uses add.word.trim cause it needs to read the words in order, it means line by line, not like the last method that had no order */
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

    public String getRandomWord() { /** this will take an random number linked to an index of the array, and will use that word as current level word, or for the endless mode, the current word */
        int index = random.nextInt(wordBank.size());
        return wordBank.get(index);
    }

    public List<String> getLevelWords(int level) { /** As the game is thougth to have a plain text taht keeps onformation on how many levels of the story modes the user has passed, it comprobates which levels has been completed by the player*/
        if (level < storyLevels.size()) {
            return storyLevels.get(level);
        }
        return new ArrayList<>();
    }
    public int getLevelCount() {

        return storyLevels.size();

    }
    public List<String> getWordBank() {
        return wordBank;
    }

}
