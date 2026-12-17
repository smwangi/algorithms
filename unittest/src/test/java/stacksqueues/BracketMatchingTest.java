package stacksqueues;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BracketMatchingTest {
    @Test
    void findsTheCloseForTheRequestedOpeningRatherThanCountingAllPairs() {
        String text = "(a(b)c)(d)";
        assertEquals(6, Parentheticals.getClosingParenthesis(text, 0));
        assertEquals(4, Parentheticals.getClosingParenthesis(text, 2));
        assertEquals(-1, Parentheticals.getClosingParenthesis("(a(b)", 0));
    }

    @Test
    void printsOneAnswerPerInputEvenAfterAnUnmatchedClosingBracket() {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream("())\n[{}]\n([)]\n".getBytes(StandardCharsets.UTF_8)));
            System.setOut(output);
            JavaStackBalancedBrackets.main(new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
        assertEquals(List.of("false", "true", "false"), bytes.toString(StandardCharsets.UTF_8).lines().toList());
    }
}
