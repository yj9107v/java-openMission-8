package lotto.domain;

import java.util.ArrayList;
import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {

    private static final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);

    @Nested
    @DisplayName("Lotto 생성자 호출 시 검증에 성공하면 객체 생성")
    class SuccessCreateInstance {

        @Test
        @DisplayName("로또 번호 검증 통과 시 객체 생성 성공")
        void given_validLottoNumber_when_of_expect_successCreateInstance() {
            Lotto lotto = Lotto.of(VALID_NUMBERS);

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

    @Nested
    @DisplayName("방어적 복사/내부 리스트 불변성 테스트")
    class ImmutabilityTest {

        @Test
        @DisplayName("외부에서 원본 리스트를 변경해도 Lotto 객체 내부 상태는 변하지 않는다")
        void given_externalListModified_when_modifyList_expect_internalListRemainsUnchanged() {
            List<Integer> original = new ArrayList<>(VALID_NUMBERS);
            Lotto lotto1 = Lotto.of(original);

            original.add(7);

            Lotto lotto2 = Lotto.of(VALID_NUMBERS);
            assertThat(lotto1).isEqualTo(lotto2);
        }

        // 반환 리스트가 없음
    }
}
