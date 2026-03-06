import java.util.*;

public class OOPSBannerAppUC7 {

    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getCharacterPattern() {
            return pattern;
        }
    }

    public static String[] getPattern(CharacterPatternMap[] patterns, char ch) {
        for (CharacterPatternMap p : patterns) {
            if (p.getCharacter() == ch) {
                return p.getCharacterPattern();
            }
        }
        return null;
    }

    public static void printBanner(String word, CharacterPatternMap[] patterns) {

        StringBuilder[] banner = new StringBuilder[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = new StringBuilder();
        }

        for (char ch : word.toCharArray()) {

            String[] charPattern = getPattern(patterns, ch);

            for (int i = 0; i < 7; i++) {
                banner[i].append(charPattern[i]).append("  ");
            }
        }

        for (StringBuilder line : banner) {
            System.out.println(line.toString());
        }
    }

    public static void main(String[] args) {

        String[] O = {
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };

        String[] P = {
                "**** ",
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
        };

        String[] S = {
                " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** "
        };

        CharacterPatternMap[] patterns = {
                new CharacterPatternMap('O', O),
                new CharacterPatternMap('P', P),
                new CharacterPatternMap('S', S)
        };

        printBanner("OOPS", patterns);
    }
}