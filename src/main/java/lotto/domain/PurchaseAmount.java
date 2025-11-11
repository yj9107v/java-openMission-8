package lotto.domain;

import lotto.domain.policy.LottoPolicy;
import lotto.message.user.LottoErrorMessage;

public class PurchaseAmount {

    private final int amount;
    private static final int PERCENT = 100;
    private static final int REMAINDER_ZERO = 0;

    private PurchaseAmount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    public static PurchaseAmount of(int amount) {
        return new PurchaseAmount(amount);
    }

    public int toTicketCount() {
        return amount / LottoPolicy.LOTTO_PRICE;
    }

    public int calculateProfitRate(int totalPrice) {
        return totalPrice / amount * PERCENT;
    }

    private void validate(int amount) {
        validateMultipleOfLottoPrice(amount);
        validateNotExceedMaxPurchaseAmount(amount);
    }

    private void validateMultipleOfLottoPrice(int amount) {
        if (amount % LottoPolicy.LOTTO_PRICE != REMAINDER_ZERO) {
            throw new IllegalArgumentException(LottoErrorMessage.INVALID_PURCHASE_UNIT.getMessage());
        }
    }

    private void validateNotExceedMaxPurchaseAmount(int amount) {
        if (amount > LottoPolicy.MAX_PURCHASE_AMOUNT) {
            throw new IllegalArgumentException(LottoErrorMessage.EXCEED_MAX_PURCHASE_AMOUNT.getMessage());
        }
    }
}
