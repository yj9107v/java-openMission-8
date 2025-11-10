package lotto.utils;

import lotto.domain.policy.LottoPolicy;
import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.LottoErrorMessage;
import lotto.validation.CommonValidator;

public final class ParseUtils {


    private ParseUtils() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(ParseUtils.class.getName()));
    }

    // 이 부분을 Controller 단에 나중에 옮기기
    public static int parsePurchaseAmount(String rawPurchaseAmount) {
        return parseIntStrict(rawPurchaseAmount, LottoPolicy.MAX_PURCHASE_AMOUNT,
                LottoErrorMessage.EXCEED_PURCHASE_AMOUNT.getMessage());
    }

    private static int parseIntStrict(String input, int maxValue, String message) {
        CommonValidator.validateBlank(input);
        CommonValidator.validateNumericStrict(input);
        CommonValidator.validateIntegerRange(input, maxValue, message);
        return Integer.parseInt(input);
    }
}
