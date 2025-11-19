package lotto.parser;

import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.ParserErrorMessage;

public final class InputParser {

    private static final String STRICT_NUMERIC_PATTERN = "[1-9]\\d*";

    private InputParser() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(InputParser.class.getName()));
    }

    public static int parseIntStrict(String input) {
        validateBlank(input);
        validateNumericStrict(input);
        validateIntegerRange(input);

        return Integer.parseInt(input);
    }

    private static void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ParserErrorMessage.INPUT_EMPTY.getMessage());
        }
    }

    private static void validateNumericStrict(String input) {
        if (!input.matches(STRICT_NUMERIC_PATTERN)) {
            throw new IllegalArgumentException(ParserErrorMessage.NOT_STRICT_NUMERIC.getMessage());
        }
    }

    private static void validateIntegerRange(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ParserErrorMessage.INTEGER_OVERFLOW.getMessage());
        }
    }
}
