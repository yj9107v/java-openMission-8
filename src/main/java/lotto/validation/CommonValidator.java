package lotto.validation;

import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.CommonErrorMessage;

public final class CommonValidator {

    private static final String STRICT_NUMERIC_PATTERN = "[1-9]\\d*";

    private CommonValidator() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(CommonValidator.class.getName()));
    }

    public static void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(CommonErrorMessage.INPUT_EMPTY.getMessage());
        }
    }

    public static void validateNumericStrict(String input) {
        if (!input.matches(STRICT_NUMERIC_PATTERN)) {
            throw new IllegalArgumentException(CommonErrorMessage.NOT_STRICT_NUMERIC.getMessage());
        }
    }

    public static void validateIntegerRange(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(CommonErrorMessage.INTEGER_OVERFLOW.getMessage());
        }
    }

    // 구입금액 검증에 넣기
    public static void validateMaxValue(int value, int maxValue, String message) {
        if (value > maxValue) {
            throw new IllegalArgumentException(message);
        }
    }

}
