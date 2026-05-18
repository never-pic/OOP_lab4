import java.util.ArrayList;
import java.util.List;

public class Text {
    private final Sentence[] sentences;

    public Text(String rawText) {
        if (rawText == null || rawText.isEmpty()) {
            throw new IllegalArgumentException("Text cannot be empty");
        }

        String cleanedText = rawText.replaceAll("[\\t ]+", " ");

        List<Sentence> tempSentences = new ArrayList<>();
        StringBuilder currentSentence = new StringBuilder();

        for (char c : cleanedText.toCharArray()) {
            currentSentence.append(c);
            if (c == '.' || c == '!' || c == '?') {
                tempSentences.add(new Sentence(currentSentence.toString()));
                currentSentence.setLength(0);
            }
        }

        if (currentSentence.length() > 0) {
            tempSentences.add(new Sentence(currentSentence.toString()));
        }

        sentences = tempSentences.toArray(new Sentence[0]);
    }

    public void processSubstrings(char startChar, char endChar) {
        for (Sentence sentence : sentences) {
            sentence.removeLongestSubstring(startChar, endChar);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence sentence : sentences) {
            sb.append(sentence.toString());
        }
        return sb.toString();
    }
}
