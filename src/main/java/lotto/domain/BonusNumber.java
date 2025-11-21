package lotto.domain;

import lotto.domain.policy.LottoPolicy;
import lotto.message.user.LottoErrorMessage;

public class BonusNumber {

    private final int number;

    private BonusNumber(WinningNumbers winningNumbers, int number) {
        validate(winningNumbers, number);
        this.number = number;
    }

    public static BonusNumber of(WinningNumbers winningNumbers, int number) {
        return new BonusNumber(winningNumbers, number);
    }

    private void validate(WinningNumbers winningNumbers, int number) {
        validateRange(number);
        winningNumbers.validateNoDuplicateBonusNumber(number);
    }

    private void validateRange(int number) {
        if ((number < LottoPolicy.MIN_NUMBER) || (number > LottoPolicy.MAX_NUMBER)) {
            throw new IllegalArgumentException(LottoErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
        }
    }

    public int number() {
        return number;
    }

}
