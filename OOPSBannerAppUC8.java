import java.util.*;

public class OOPSBannerAppUC8 {

    public static HashMap<Character, String[]> buildCharacterPatterns() {

        HashMap<Character, String[]> map = new HashMap<>();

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

        map.put('O', O);
        map.put('P', P);
        map.put('S', S);

        return map;
    }

    public static void printBanner(String word, HashMap<Character, String[]> map) {

        StringBuilder[] banner = new StringBuilder[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = new StringBuilder();
        }

        for (char c : word.toCharArray()) {

            String[] pattern = map.get(c);

            for (int i = 0; i < 7; i++) {
                banner[i].append(pattern[i]).append("  ");
            }
        }

        for (StringBuilder line : banner) {
            System.out.println(line.toString());
        }
    }

    public static void main(String[] args) {

        HashMap<Character, String[]> patterns = buildCharacterPatterns();

        printBanner("OOPS", patterns);
    }
}