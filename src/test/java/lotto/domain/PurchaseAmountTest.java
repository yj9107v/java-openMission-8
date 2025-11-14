package lotto.domain;

import static lotto.domain.policy.LottoPolicy.LOTTO_PRICE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class PurchaseAmountTest {

    @Nested
    @DisplayName("PurchaseAmount 생성자 호출 시 검증 성공/실패 여부에 객체 생성")
    class createInstance {

        @Test
        @DisplayName("구입금액 검증 통과 시 객체 생성 성공")
        void given_validPurchaseAmount_when_of_expect_successCreateInstance() {
            PurchaseAmount amount = PurchaseAmount.of(LOTTO_PRICE);

            assertThat(amount).isNotNull();
        }

        @ParameterizedTest(name = "[{index}] 구입금액: {0}원 -> 로또 가격 배수 아님")
        @ValueSource(ints = {1_001, 2_999, 3_100})
        @DisplayName("구입금액 로또 가격 배수 아닐 경우 예외가 발생하며 객체 생성 실패")
        void given_notMultipleOfLottoPrice_when_of_expect_failureCreateInstance(int purchaseAmount) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> PurchaseAmount.of(purchaseAmount))
                    .withMessage(LottoErrorMessage.INVALID_PURCHASE_UNIT.getMessage());
        }

        @ParameterizedTest(name = "[{index}] 구입금액: {0}원 -> 최대 금액 초과")
        @ValueSource(ints = {20_001, 21_000, 30_000})
        @DisplayName("구입금액 로또 최대 구입금액 넘을 경우 예외가 발생하며 객체 생성 실패")
        void given_exceedMaxPurchaseAmount_when_of_expect_failureCreateInstance(int purchaseAmount) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> PurchaseAmount.of(purchaseAmount))
                    .withMessage(LottoErrorMessage.EXCEED_MAX_PURCHASE_AMOUNT.getMessage());
        }
    }

    @Nested
    @DisplayName("PurchaseAmount 객체 생성 후 로또 티켓 개수 변환")
    class ToTicketCount {

        @ParameterizedTest(name = "[{index}] 구입금액: {0}원 -> 티켓 발행")
        @ValueSource(ints = {1000, 2000, 10000})
        void given_createInstance_when_toTicketCount_expect_returnTicketCount(int amount) {
            PurchaseAmount purchaseAmount = PurchaseAmount.of(amount);
            int ticketCount = purchaseAmount.toTicketCount();

            assertThat(ticketCount).isEqualTo(amount / LOTTO_PRICE);
        }
    }

}
