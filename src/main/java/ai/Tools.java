package ai;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Tools {

    // Accepts exactly one operation, such as "2500 - 1999" or "250 * 3"
    private static final Pattern SIMPLE_MATH =
            Pattern.compile("^\\s*(-?\\d+(?:\\.\\d+)?)\\s*([+\\-*/])\\s*(-?\\d+(?:\\.\\d+)?)\\s*$");

    public static String calculator(String expression) {
        Matcher m = SIMPLE_MATH.matcher(expression);
        if (!m.matches()) {
            return "ERROR: calculator only accepts one operation like 2500 - 1999";
        }
        double a = Double.parseDouble(m.group(1));
        double b = Double.parseDouble(m.group(3));
        double result;
        switch (m.group(2)) {
            case "+": result = a + b; break;
            case "-": result = a - b; break;
            case "*": result = a * b; break;
            default:
                if (b == 0) {
                    return "ERROR: division by zero";
                }
                result = a / b;
        }
        return (result == Math.floor(result)) ? String.valueOf((long) result) : String.valueOf(result);
    }

    public static String currentDate() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy"));
    }

    public static String faqSearch(FaqRetriever retriever, String query) {
        List<String> chunks = retriever.retrieve(query, 2);
        return chunks.isEmpty() ? "No relevant FAQ entry found." : String.join("\n", chunks);
    }
}