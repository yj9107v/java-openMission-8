package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class BonusNumberTest {

    @Nested
    @DisplayName("BonusNumber 생성 검증")
    class createInstanceTest {

        @Test
        @DisplayName("올바른 값이 전달되면 BonusNumber 객체를 생성한다")
        void given_validBonusNumber_when_of_then_createInstance() {
            int validValue = 7;
            BonusNumber bonusNumber = BonusNumber.of(validValue);

            assertThat(bonusNumber).isNotNull();
        }

        @Test
        @DisplayName("로또 번호에 1 ~ 45 범위에 해당되지 않으면 예외가 발생하며 객체 생성 실패한다")
        void given_outOfRangeLottoNumber_when_of_then_throwException() {
            int invalidValue = 46;

            assertThatIllegalArgumentException()
                    .isThrownBy(() -> BonusNumber.of(invalidValue))
                    .withMessage(LottoErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
        }
    }
}
