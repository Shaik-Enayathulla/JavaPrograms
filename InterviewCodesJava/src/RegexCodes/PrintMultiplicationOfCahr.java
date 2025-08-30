package RegexCodes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PrintMultiplicationOfCahr {

	public static void main(String[] args) {
        String input = "2(a(2(bc)))";
        String output = decodeString(input);
        System.out.println("Decoded Output: " + output); // abcabc
    }

    public static String decodeString(String s) {
        Pattern pattern = Pattern.compile("(\\d+)\\(([^()]+)\\)");

        while (s.contains("(")) {
            Matcher matcher = pattern.matcher(s);
            StringBuffer sb = new StringBuffer();

            while (matcher.find()) {
                int count = Integer.parseInt(matcher.group(1));
                String content = matcher.group(2);
                String repeated = content.repeat(count);
                matcher.appendReplacement(sb, Matcher.quoteReplacement(repeated));
            }

            matcher.appendTail(sb);
            s = sb.toString();
        }

        return s;
    }
}
