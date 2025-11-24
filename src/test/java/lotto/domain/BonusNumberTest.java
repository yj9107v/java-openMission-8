package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BonusNumberTest {

    @Nested
    @DisplayName("BonusNumber 생성 검증")
    class createInstanceTest {

        private static final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
        private final WinningNumbers winningNumbers = WinningNumbers.of(VALID_NUMBERS);

        @Test
        @DisplayName("올바른 값이 전달되면 BonusNumber 객체를 생성한다")
        void given_validBonusNumber_when_of_then_createInstance() {
            int validValue = 7;
            BonusNumber bonusNumber = BonusNumber.of(winningNumbers, validValue);

            assertThat(bonusNumber).isNotNull();
        }

        @ParameterizedTest(name = "[{index}] 보너스 번호: {0}번 -> 범위 아님")
        @ValueSource(ints = {0, 46, 100})
        @DisplayName("로또 번호는 1 ~ 45 범위에 해당되지 않으면 예외가 발생하며 객체 생성 실패한다")
        void given_outOfRangeLottoNumber_when_of_then_throwException(int invalidValue) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> BonusNumber.of(winningNumbers, invalidValue))
                    .withMessage(LottoErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
        }
    }
}
