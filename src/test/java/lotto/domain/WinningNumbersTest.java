package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class WinningNumbersTest {

    private static final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
    private static final WinningNumbers winningNumbers = WinningNumbers.of(VALID_NUMBERS);

    @Nested
    @DisplayName("WinningNumbers 생성 검증")
    class createInstanceTest {

        @Test
        @DisplayName("올바른 값이 전달되면 WinningNumbers 객체를 생성한다")
        void given_validWinningNumbers_when_of_then_createInstance() {
            assertThat(winningNumbers).isNotNull();
        }

        @Test
        @DisplayName("null이 전달되면 예외를 던진다")
        void given_nullArgument_when_of_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> WinningNumbers.of(null))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }

    // Lotto에서 방어적 복사/내부 불변성 테스트 완료, WinningNumbers는 불변 테스트 필요 X

    @Nested
    @DisplayName("WinningNumbers 보너스 번호와 중복 검증")
    class BonusNumberDuplicateValidation {

        @ParameterizedTest(name = "[{index}] 보너스 번호: {0} -> 정상")
        @ValueSource(ints = {7, 8, 9})
        @DisplayName("보너스 번호가 당첨 번호와 중복되지 않으면 예외를 던지지 않는다")
        void given_noDuplicateBonusNumber_when_validateNoDuplicatedBonusNumber_then_doesNotThrowException(
                int bonusNumber) {
            assertThatCode(() -> winningNumbers.validateNoDuplicateBonusNumber(bonusNumber))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest(name = "[{index}] 보너스 번호: {0} -> 예외 발생")
        @ValueSource(ints = {1, 2, 3, 4, 5, 6})
        @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외를 던진다")
        void given_duplicateBonusNumber_when_validateNoDuplicatedBonusNumber_then_throwException(int bonusNumber) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> winningNumbers.validateNoDuplicateBonusNumber(bonusNumber))
                    .withMessage(LottoErrorMessage.BONUS_NUMBER_DUPLICATED_WITH_WINNING.getMessage());
        }
    }

}
