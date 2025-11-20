package lotto.domain;

import lotto.domain.policy.LottoPolicy;
import lotto.message.user.LottoErrorMessage;

public class BonusNumber {

    private final int number;

    private BonusNumber(int number) {
        validateRange(number);
        this.number = number;
    }

    public static BonusNumber of(int number) {
        return new BonusNumber(number);
    }

    private void validateRange(int number) {
        if ((number < LottoPolicy.MIN_NUMBER) || (number > LottoPolicy.MAX_NUMBER)) {
            throw new IllegalArgumentException(LottoErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
        }
    }

}
