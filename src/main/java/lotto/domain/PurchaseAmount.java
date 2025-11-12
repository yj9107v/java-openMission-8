package lotto.domain;

import java.util.Objects;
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

    // 로또 결과에 메서드 옮기기
    public double calculateProfitRate(int totalPrice) {
        return (double) totalPrice / amount * PERCENT;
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

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        PurchaseAmount that = (PurchaseAmount) object;
        return amount == that.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(amount);
    }
}
