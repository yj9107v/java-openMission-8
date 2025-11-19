package lotto.domain;

import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;

public class WinningNumbers {

    private final Lotto winningLotto;

    private WinningNumbers(Lotto winningLotto) {
        validateNotNullOrEmpty(winningLotto);
        this.winningLotto = winningLotto;
    }

    public static WinningNumbers of(List<Integer> numbers) {
        return new WinningNumbers(Lotto.of(numbers));
    }

    public List<Integer> numbers() {
        return winningLotto.numbers();
    }

    private void validateNotNullOrEmpty(Lotto winningLotto) {
        if (winningLotto == null) {
            throw new IllegalArgumentException(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }
}
