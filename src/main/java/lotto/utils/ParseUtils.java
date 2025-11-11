package lotto.utils;

import lotto.message.developer.DeveloperErrorMessage;
import lotto.validation.CommonValidator;

public final class ParseUtils {

    private ParseUtils() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(ParseUtils.class.getName()));
    }

    public static int parseIntStrict(String input) {
        CommonValidator.validateBlank(input);
        CommonValidator.validateNumericStrict(input);
        CommonValidator.validateIntegerRange(input);

        return Integer.parseInt(input);
    }
}
