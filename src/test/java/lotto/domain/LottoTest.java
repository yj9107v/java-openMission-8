package lotto.domain;

import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {

    @Nested
    @DisplayName("Lotto 생성자 호출 시 검증에 성공하면 객체 생성")
    class SuccessCreateInstance {

        @Test
        @DisplayName("로또 번호 검증 통과 시 객체 생성 성공")
        void given_validLottoNumber_when_of_expect_successCreateInstance() {
            Lotto lotto = Lotto.of(List.of(1, 2, 3, 4, 5, 6));

            assertThat(lotto).isNotNull();
        }

    }

    @Nested
    @DisplayName("Lotto 생성자 호출 시 검증에 실패하면 예외를 던짐")
    class FailureCreateInstance {

        @Test
        @DisplayName("로또 번호의 개수가 6개가 넘어가면 예외가 발생하며 객체 생성 실패")
        void given_exceedLottoCount_when_of_expect_failureCreateInstance() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5, 6, 7)))
                    .withMessage(LottoErrorMessage.INVALID_NUMBER_COUNT.getMessage());
        }

        @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생하며 객체 생성 실패")
        @Test
        void given_duplicatedLottoNumber_when_of_expect_failureCreateInstance() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(List.of(1, 1, 3, 4, 5, 5)))
                    .withMessage(LottoErrorMessage.DUPLICATED_NUMBER.getMessage());
        }

        @DisplayName("로또 번호에 1 ~ 45 범위에 해당되지 않으면 예외가 발생하며 객체 생성 실패")
        @Test
        void given_outOfRangeLottoNumber_when_of_expect_failureCreateInstance() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(List.of(1, 224, 3, 4, 55, 6)))
                    .withMessage(LottoErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
        }
    }
}
