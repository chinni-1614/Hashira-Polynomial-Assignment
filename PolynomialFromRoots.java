import java.math.BigInteger;
import java.util.*;

public class PolynomialFromRoots {

    public static void main(String[] args) {
        String input = "{\n" +
                "  \"keys\": {\n" +
                "    \"n\": 10,\n" +
                "    \"k\": 7\n" +
                "  },\n" +
                "  \"1\": {\"base\": \"6\", \"value\": \"13444211440455345511\"},\n" +
                "  \"2\": {\"base\": \"15\", \"value\": \"aed7015a346d635\"},\n" +
                "  \"3\": {\"base\": \"15\", \"value\": \"6aeeb69631c227c\"},\n" +
                "  \"4\": {\"base\": \"16\", \"value\": \"e1b5e05623d881f\"},\n" +
                "  \"5\": {\"base\": \"8\", \"value\": \"316034514573652620673\"},\n" +
                "  \"6\": {\"base\": \"3\", \"value\": \"2122212201122002221120200210011020220200\"},\n" +
                "  \"7\": {\"base\": \"3\", \"value\": \"20120221122211000100210021102001201112121\"},\n" +
                "  \"8\": {\"base\": \"6\", \"value\": \"20220554335330240002224253\"},\n" +
                "  \"9\": {\"base\": \"12\", \"value\": \"45153788322a1255483\"},\n" +
                "  \"10\": {\"base\": \"7\", \"value\": \"1101613130313526312514143\"}\n" +
                "}";
        int n = extractInt(input, "\"n\":");
        int k = extractInt(input, "\"k\":");

        System.out.println("Number of roots (n): " + n);
        System.out.println("Required roots (k): " + k);

        List<BigInteger> roots = new ArrayList<>();
        for (int i = 1; i <= k; i++) {
            String baseStr = extractValueForKey(input, "\"" + i + "\":", "\"base\"");
            String valStr = extractValueForKey(input, "\"" + i + "\":", "\"value\"");

            int base = Integer.parseInt(baseStr);
            BigInteger root = new BigInteger(valStr, base);
            roots.add(root);
            System.out.println("Root " + i + " (base " + base + "): " + valStr + " = " + root);
        }
        List<BigInteger> coeffs = buildPolynomialFromRoots(roots);

        System.out.println("\nPolynomial coefficients (highest degree to constant):");
        for (BigInteger c : coeffs) {
            System.out.println(c);
        }
    }
    private static int extractInt(String input, String key) {
        int idx = input.indexOf(key);
        if (idx == -1) return -1;
        int start = idx + key.length();
        int end = input.indexOf(",", start);
        if (end == -1) end = input.indexOf("}", start);
        String numStr = input.substring(start, end).replaceAll("[^0-9]", "");
        return Integer.parseInt(numStr);
    }
    private static String extractValueForKey(String input, String mainKey, String subKey) {
        int mainIdx = input.indexOf(mainKey);
        if (mainIdx == -1) return null;
        int subIdx = input.indexOf(subKey, mainIdx);
        if (subIdx == -1) return null;
        int colonIdx = input.indexOf(":", subIdx);
        int startQuote = input.indexOf("\"", colonIdx);
        int endQuote = input.indexOf("\"", startQuote + 1);
        return input.substring(startQuote + 1, endQuote);
    }
    private static List<BigInteger> buildPolynomialFromRoots(List<BigInteger> roots) {
        List<BigInteger> coeffs = new ArrayList<>();
        coeffs.add(BigInteger.ONE);

        for (BigInteger r : roots) {
            List<BigInteger> newCoeffs = new ArrayList<>();
            newCoeffs.add(coeffs.get(0).negate().multiply(r));

            for (int i = 1; i < coeffs.size(); i++) {
                BigInteger val = coeffs.get(i - 1).subtract(coeffs.get(i).multiply(r));
                newCoeffs.add(val);
            }
            newCoeffs.add(coeffs.get(coeffs.size() - 1));
            coeffs = newCoeffs;
        }
        Collections.reverse(coeffs);
        return coeffs;
    }
}