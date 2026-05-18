public class Punctuation implements SentenceElement {
    private final char symbol;

    public Punctuation(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public int getLength() {
        return 1;
    }

    @Override
    public char charAt(int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return symbol;
    }

    @Override
    public String toString() {
        return String.valueOf(symbol);
    }
}