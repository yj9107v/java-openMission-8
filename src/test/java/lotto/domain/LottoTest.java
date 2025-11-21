package lotto.domain;

import java.util.ArrayList;
import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {

    private static final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
    private static final Lotto validLotto = Lotto.of(VALID_NUMBERS);

    @Nested
    @DisplayName("Lotto 생성 시 검증에 성공하면 객체 생성")
    class SuccessCreateInstanceTest {

        @Test
        @DisplayName("올바른 값이 전달되면 Lotto 객체를 생성한다")
        void given_validLottoNumber_when_of_then_successCreateInstance() {
            assertThat(validLotto).isNotNull();
            assertThat(validLotto.numbers()).isEqualTo(VALID_NUMBERS);
        }

    }

    @Nested
    @DisplayName("Lotto 생성 시 검증에 실패하면 예외를 던짐")
    class FailureCreateInstanceTest {

        @Test
        @DisplayName("Lotto.of()에 null이 전달되면 예외를 던진다")
        void given_nullArgument_when_of_then_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(null))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }

        @Test
        @DisplayName("빈 리스트가 전달되면 예외를 던진다")
        void given_emptyList_when_of_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(new ArrayList<>()))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }

        @Test
        @DisplayName("로또 번호의 개수가 6개가 넘어가면 예외가 발생하며 객체 생성 실패")
        void given_exceedLottoCount_when_of_then_failureCreateInstance() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5, 6, 7)))
                    .withMessage(LottoErrorMessage.INVALID_NUMBER_COUNT.getMessage());
        }

        @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생하며 객체 생성 실패")
        @Test
        void given_duplicatedLottoNumber_when_of_then_failureCreateInstance() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(List.of(1, 1, 3, 4, 5, 5)))
                    .withMessage(LottoErrorMessage.DUPLICATED_NUMBER.getMessage());
        }

        @DisplayName("로또 번호에 1 ~ 45 범위에 해당되지 않으면 예외가 발생하며 객체 생성 실패")
        @Test
        void given_outOfRangeLottoNumber_when_of_then_failureCreateInstance() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> Lotto.of(List.of(1, 224, 3, 4, 55, 6)))
                    .withMessage(LottoErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
        }
    }

    @Nested
    @DisplayName("Lotto 방어적 복사/내부 리스트 불변성 테스트")
    class ImmutabilityTest {

        private final int EXTRA_VALUE = 7;

        @Test
        @DisplayName("생성 시 전달된 리스트를 수정해도 Lotto 내부 상태는 변경되지 않는다")
        void given_externalListModified_when_modifyList_then_internalListRemainsUnchanged() {
            List<Integer> original = new ArrayList<>(VALID_NUMBERS);
            Lotto lotto = Lotto.of(original);

            original.add(EXTRA_VALUE);

            assertThat(lotto).isEqualTo(validLotto);
        }

        @Test
        @DisplayName("numbers()가 반환한 외부 리스트는 수정할 수 없다")
        void given_integers_when_numbers_then_returnedListIsUnmodifiable() {
            List<Integer> returnLotto = validLotto.numbers();

            assertThatThrownBy(() -> returnLotto.add(EXTRA_VALUE))
                    .isInstanceOf(UnsupportedOperationException.class);
        }
    }

    @Nested
    @DisplayName("Lotto 두 로또 번호의 일치 개수 계산")
    class CountMatchWithTest {

        @Test
        @DisplayName("당첨 로또와 비교했을 때 일치하는 번호 개수를 반환한다")
        void given_winningLotto_when_countMatchWith_then_returnsMatchCount() {
            Lotto winningLotto = Lotto.of(List.of(4, 5, 6, 7, 8, 9));

            int expect = 3;
            assertThat(validLotto.countMatchWith(winningLotto)).isEqualTo(expect);
        }
    }

    @Nested
    @DisplayName("Lotto 숫자 포함 여부 조회")
    class ContainTest {

        @ParameterizedTest(name = "[{index}] 포함된 숫자: {0} -> true 반환")
        @ValueSource(ints = {1, 2, 3, 4, 5, 6})
        @DisplayName("로또 번호에 포함된 숫자라면 true를 반환한다")
        void given_numberIncludeLotto_when_isContain_then_true(int number) {
            assertThat(validLotto.isContain(number)).isTrue();
        }

        @ParameterizedTest(name = "[{index}] 포함되지 않은 숫자: {0} -> false 반환")
        @ValueSource(ints = {7, 8, 9})
        @DisplayName("로또 번호에 포함되지 않은 숫자라면 false를 반환한다")
        void given_numberNotIncludeLotto_when_isContain_false(int number) {
            assertThat(validLotto.isContain(number)).isFalse();
        }
    }
}
