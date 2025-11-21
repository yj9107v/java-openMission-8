package lotto.domain;

import java.util.List;
import lotto.message.user.LottoErrorMessage;

public class WinningNumbers {

    private final Lotto winningLotto;

    private WinningNumbers(Lotto winningLotto) {
        this.winningLotto = winningLotto;
    }

    public static WinningNumbers of(List<Integer> numbers) {
        return new WinningNumbers(Lotto.of(numbers));
    }

    public void validateNoDuplicateBonusNumber(int bonusNumber) {
        if (winningLotto.isContain(bonusNumber)) {
            throw new IllegalArgumentException(LottoErrorMessage.BONUS_NUMBER_DUPLICATED_WITH_WINNING.getMessage());
        }
    }

    public List<Integer> numbers() {
        return winningLotto.numbers();
    }

}
