package lotto.validation;

import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.CommonErrorMessage;
import org.junit.platform.commons.util.StringUtils;

public final class CommonValidator {

    private static final String STRICT_NUMERIC_PATTERN = "[1-9]\\d*";

    private CommonValidator() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(CommonValidator.class.getName()));
    }

    public static void validateBlank(String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException(CommonErrorMessage.INPUT_EMPTY.getMessage());
        }
    }

    public static void validateNumericStrict(String input) {
        if (input.matches(STRICT_NUMERIC_PATTERN)) {
            throw new IllegalArgumentException(CommonErrorMessage.NOT_STRICT_NUMERIC.getMessage());
        }
    }

    public static void validateIntegerRange(String input, int maxValue, String message) {
        try {
            int value = Integer.parseInt(input);

            if (value > maxValue) {
                throw new IllegalArgumentException(message);
            }

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(CommonErrorMessage.INTEGER_OVERFLOW.getMessage());
        }
    }

}
