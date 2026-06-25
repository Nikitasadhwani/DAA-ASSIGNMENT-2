public class Q2_boyer_moore {

    static int[] computePrefix(String p) {
        int m = p.length();
        int[] pi = new int[m + 1];
        int k = 0;
        for (int q = 2; q <= m; q++) {
            while (k > 0 && p.charAt(k) != p.charAt(q - 1))
                k = pi[k];
            if (p.charAt(k) == p.charAt(q - 1))
                k++;
            pi[q] = k;
        }
        return pi;
    }

    static int[] computeGoodSuffix(String pattern) {
        int m = pattern.length();
        int[] gamma = new int[m + 1];
        int[] pi    = computePrefix(pattern);
        int[] piRev = computePrefix(
                new StringBuilder(pattern).reverse().toString());

        for (int j = 0; j <= m; j++)
            gamma[j] = m - pi[m];

        for (int l = 1; l <= m; l++) {
            int j = m - piRev[l];
            if (gamma[j] > l - piRev[l])
                gamma[j] = l - piRev[l];
        }
        return gamma;
    }


    static int[] badCharShift(String pattern, char badChar, int j) {
        for (int k = j - 1; k >= 0; k--) {
            if (pattern.charAt(k) == badChar) {
                int display     = j - k - 1;
                int actualShift = j - k;
                return new int[]{display, actualShift};
            }
        }

        int val = j + 1;
        return new int[]{val, val};
    }

    static void boyerMooreMatcher(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        int[] gamma = computeGoodSuffix(pattern);

        System.out.println("Text   : " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println();

        int s    = 0;
        int step = 1;

        while (s <= n - m) {
            int j = m - 1;


            while (j >= 0 && pattern.charAt(j) == text.charAt(s + j))
                j--;

            String pAligned = " ".repeat(s) + pattern;

            if (j < 0) {
                System.out.println("Step " + step + ":");
                System.out.println("  T: " + text);
                System.out.println("  P: " + pAligned);
                System.out.println("  => Match found at index " + s);
                return;
            }

            char badChar  = text.charAt(s + j);
            int[] bcResult = badCharShift(pattern, badChar, j);
            int bcDisplay  = bcResult[0];
            int bcActual   = bcResult[1];

            int gsShift = (j < m - 1) ? gamma[j + 1] : 0;


            int shift = Math.max(bcActual, gsShift);
            if (shift < 1) shift = 1;

            System.out.println("Step " + step + ":");
            System.out.println("  T: " + text);
            System.out.printf ("  P: %-70s  bc: %d   gs: %d%n",
                    pAligned, bcDisplay, gsShift);
            System.out.println();

            s += shift;
            step++;
        }

        System.out.println("Pattern not found.");
    }

    public static void main(String[] args) {
        String text    = "Insertion sort typically has a smaller constant factor than merge sort";
        String pattern = "sort";
        boyerMooreMatcher(text, pattern);
    }
}