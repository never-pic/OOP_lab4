import java.util.ArrayList;
import java.util.List;

public class Sentence {
    private SentenceElement[] elements;

    public Sentence(String sentenceString) {
        List<SentenceElement> tempList = new ArrayList<>();
        StringBuilder currentWord = new StringBuilder();

        for (char c : sentenceString.toCharArray()) {
            if (Character.isLetter(c)) {
                currentWord.append(c);
            } else {
                if (currentWord.length() > 0) {
                    tempList.add(new Word(currentWord.toString()));
                    currentWord.setLength(0);
                }
                tempList.add(new Punctuation(c));
            }
        }
        if (currentWord.length() > 0) {
            tempList.add(new Word(currentWord.toString()));
        }

        elements = tempList.toArray(new SentenceElement[0]);
    }

    private int getTotalLength() {
        int length = 0;
        for (SentenceElement el : elements) {
            length += el.getLength();
        }
        return length;
    }

    private char charAt(int globalIndex) {
        int current = 0;
        for (SentenceElement el : elements) {
            if (globalIndex < current + el.getLength()) {
                return el.charAt(globalIndex - current);
            }
            current += el.getLength();
        }
        throw new IndexOutOfBoundsException("Index out of bounds");
    }

    public void removeLongestSubstring(char startChar, char endChar) {
        int totalLength = getTotalLength();
        int maxLength = -1;
        int bestStart = -1;
        int bestEnd = -1;

        for (int i = 0; i < totalLength; i++) {
            if (Character.toLowerCase(charAt(i)) == Character.toLowerCase(startChar)) {
                for (int j = totalLength - 1; j >= i; j--) {
                    if (Character.toLowerCase(charAt(j)) == Character.toLowerCase(endChar)) {
                        int currentLength = j - i + 1;
                        if (currentLength > maxLength) {
                            maxLength = currentLength;
                            bestStart = i;
                            bestEnd = j;
                        }
                        break;
                    }
                }
            }
        }

        if (bestStart != -1) {
            executeRemoval(bestStart, bestEnd);
        }
    }

    private void executeRemoval(int bestStart, int bestEnd) {
        int globalIndex = 0;
        boolean[] toRemoveFull = new boolean[elements.length];
        List<Runnable> wordModifications = new ArrayList<>();

        for (int i = 0; i < elements.length; i++) {
            SentenceElement el = elements[i];
            int len = el.getLength();
            int elStart = globalIndex;
            int elEnd = globalIndex + len - 1;

            if (elEnd >= bestStart && elStart <= bestEnd) {
                if (elStart >= bestStart && elEnd <= bestEnd) {
                    toRemoveFull[i] = true;
                } else if (el instanceof Word) {
                    Word w = (Word) el;
                    int startRemoval = Math.max(0, bestStart - elStart);
                    int endRemoval = Math.min(len - 1, bestEnd - elStart);
                    wordModifications.add(() -> w.removeLetters(startRemoval, endRemoval));
                }
            }
            globalIndex += len;
        }

        for (Runnable mod : wordModifications) {
            mod.run();
        }

        List<SentenceElement> survivedElements = new ArrayList<>();
        for (int i = 0; i < elements.length; i++) {
            if (!toRemoveFull[i] && elements[i].getLength() > 0) {
                survivedElements.add(elements[i]);
            }
        }
        elements = survivedElements.toArray(new SentenceElement[0]);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (SentenceElement el : elements) {
            sb.append(el.toString());
        }
        return sb.toString();
    }
}