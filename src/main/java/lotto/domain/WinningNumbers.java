package lotto.domain;

import java.util.List;

public class WinningNumbers {

    private final Lotto winningLotto;

    private WinningNumbers(Lotto winningLotto) {
        this.winningLotto = winningLotto;
    }

    public static WinningNumbers of(List<Integer> numbers) {
        return new WinningNumbers(Lotto.of(numbers));
    }

    public List<Integer> numbers() {
        return winningLotto.numbers();
    }

}
