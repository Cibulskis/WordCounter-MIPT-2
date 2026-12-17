package com.example.counterv202610191030;

/**
 * Teksto metrikos, atskirtos nuo ekrano, kad jas būtų galima naudoti ir be Android.
 * Sakiniai skaidomi pagal „.“, „!“ ir „?“. Žodis yra tarpais atskirta dalis, kurioje
 * yra bent viena raidė. Rašybos ženklai yra visi simboliai, įskaitant tarpus.
 * Skaičius yra vientisa skaitmenų seka.
 */
public class TextAnalyzer {

    public static final class Result {
        public final int sentences;
        public final int words;
        public final int characters;
        public final int numbers;

        public Result(int sentences, int words, int characters, int numbers) {
            this.sentences = sentences;
            this.words = words;
            this.characters = characters;
            this.numbers = numbers;
        }
    }

    public Result analyze(String text) {
        return new Result(
                countSentences(text),
                countWords(text),
                countCharacters(text),
                countNumbers(text)
        );
    }

    public int countSentences(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        int sentences = 0;
        for (String part : text.split("[.!?]+")) {
            if (!part.trim().isEmpty()) {
                sentences++;
            }
        }
        return sentences;
    }

    public int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        int words = 0;
        for (String token : text.trim().split("\\s+")) {
            if (containsLetter(token)) {
                words++;
            }
        }
        return words;
    }

    public int countCharacters(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return text.codePointCount(0, text.length());
    }

    /**
     * Viena istorijos eilutė. Kiekvienas eilutės lūžis tampa tarpu, todėl
     * rodomo teksto ilgis sutampa su {@link #countCharacters(String)}.
     */
    public String toSingleLine(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        return text.replace('\r', ' ').replace('\n', ' ');
    }

    public int countNumbers(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        int numbers = 0;
        boolean insideNumber = false;
        for (int offset = 0; offset < text.length(); ) {
            int codePoint = text.codePointAt(offset);
            if (Character.isDigit(codePoint)) {
                if (!insideNumber) {
                    numbers++;
                    insideNumber = true;
                }
            } else {
                insideNumber = false;
            }
            offset += Character.charCount(codePoint);
        }
        return numbers;
    }

    private boolean containsLetter(String token) {
        for (int offset = 0; offset < token.length(); ) {
            int codePoint = token.codePointAt(offset);
            if (Character.isLetter(codePoint)) {
                return true;
            }
            offset += Character.charCount(codePoint);
        }
        return false;
    }
}
