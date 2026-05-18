public class Word implements SentenceElement {
    private Letter[] letters;

    public Word(String wordString) {
        letters = new Letter[wordString.length()];
        for (int i = 0; i < wordString.length(); i++) {
            letters[i] = new Letter(wordString.charAt(i));
        }
    }

    @Override
    public int getLength() {
        return letters.length;
    }

    @Override
    public char charAt(int index) {
        return letters[index].getCharacter();
    }

    public void removeLetters(int start, int end) {
        if (start < 0 || end >= letters.length || start > end) {
            return;
        }

        int toRemove = end - start + 1;
        Letter[] newLetters = new Letter[letters.length - toRemove];

        int currentIndex = 0;
        for (int i = 0; i < letters.length; i++) {
            if (i < start || i > end) {
                newLetters[currentIndex++] = letters[i];
            }
        }
        letters = newLetters;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter letter : letters) {
            sb.append(letter.toString());
        }
        return sb.toString();
    }
}