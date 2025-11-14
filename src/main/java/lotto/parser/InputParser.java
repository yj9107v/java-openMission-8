package lotto.parser;

import lotto.message.developer.DeveloperErrorMessage;
import lotto.validation.CommonValidator;

public final class InputParser {

    private InputParser() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(InputParser.class.getName()));
    }

    public static int parseIntStrict(String input) {
        CommonValidator.validateBlank(input);
        CommonValidator.validateNumericStrict(input);
        CommonValidator.validateIntegerRange(input);

        return Integer.parseInt(input);
    }
}
