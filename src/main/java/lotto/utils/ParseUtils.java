package lotto.utils;

import lotto.domain.policy.LottoPolicy;
import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.CommonErrorMessage;
import lotto.message.user.LottoErrorMessage;
import org.junit.platform.commons.util.StringUtils;

public final class ParseUtils {

    private static final String STRICT_NUMERIC_PATTERN = "[1-9]\\d*";

    private ParseUtils() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(ParseUtils.class.getName()));
    }

    // 이 부분을 Controller 단에 나중에 옮기기
    public static int parsePurchaseAmount(String rawPurchaseAmount) {
        return parseIntStrict(rawPurchaseAmount, LottoPolicy.MAX_PURCHASE_AMOUNT, LottoErrorMessage.EXCEED_PURCHASE_AMOUNT.getMessage());
    }

    private static int parseIntStrict(String input, int maxValue, String message) {
        validateBlank(input);
        validateNumericStrict(input);
        validateIntegerRange(input, maxValue, message);
        return Integer.parseInt(input);
    }

    private static void validateBlank(String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException(CommonErrorMessage.INPUT_EMPTY.getMessage());
        }
    }

    private static void validateNumericStrict(String input) {
        if (input.matches(STRICT_NUMERIC_PATTERN)) {
            throw new IllegalArgumentException(CommonErrorMessage.NOT_STRICT_NUMERIC.getMessage());
        }
    }

    private static void validateIntegerRange(String input, int maxValue, String message) {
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
