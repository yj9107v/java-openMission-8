package lotto.validation;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import lotto.message.user.CommonErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class CommonValidatorTest {

    private final String input = "20000";

    @Nested
    @DisplayName("입력값이 비어있는지 검증")
    class ValidateBlank {

        @Test
        @DisplayName("입력값이 비어있지 않으면 예외를 던지지 않는다")
        void given_notEmptyInput_when_validateBlank_expect_doesNotThrowException() {
            assertThatCode(() -> CommonValidator.validateBlank(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest(name = "[{index}] input=\"{0}\" → 예외 발생")
        @NullAndEmptySource
        @ValueSource(strings = {" ", "\t", "\n"})
        @DisplayName("입력값이 비어있거나 공백이면 예외를 던진다")
        void given_emptyInput_when_validateBlank_expect_throwException(String input) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> CommonValidator.validateBlank(input))
                    .withMessage(CommonErrorMessage.INPUT_EMPTY.getMessage());
        }

    }

    @Nested
    @DisplayName("입력값이 엄격한 숫자인지 검증 (0, 0으로 시작하는 숫자, 음수, 공백 섞인 숫자 -> 해당되지 않아야 엄격한 숫자)")
    class ValidateNumericStrict {

        @Test
        @DisplayName("입력값이 엄격한 숫자면 예외를 던지지 않는다 (0, 0으로 시작하는 숫자, 음수, 공백 섞인 숫자 -> 중에 해당 X)")
        void given_strictNumericInput_when_validateNumericStrict_expect_doesNotThrowException() {
            assertThatCode(() -> CommonValidator.validateNumericStrict(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest(name = "[{index}] input=\"{0}\" → 예외 발생")
        @ValueSource(strings = {"0", "01", "-1", "1 2"})
        @DisplayName("입력값이 엄격한 숫자가 아니라면 예외를 던진다(0, 0으로 시작하는 숫자, 음수, 공백 섞인 숫자 -> 중에 해당된 경우 예외)")
        void given_notStrictNumericInput_when_validateNumericStrict_expect_throwException(String input) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> CommonValidator.validateNumericStrict(input))
                    .withMessage(CommonErrorMessage.NOT_STRICT_NUMERIC.getMessage());
        }

    }

    @Nested
    @DisplayName("입력값의 정수 범위 검증")
    class ValidateIntegerRange {

        @Test
        @DisplayName("입력값이 정수 범위 안에 들면 예외를 던지지 않는다")
        void given_integerRangeInput_when_validateIntegerRange_expect_doesNotThrowException() {
            assertThatCode(() -> CommonValidator.validateIntegerRange(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest(name = "[{index}] input=\"{0}\" → 예외 발생")
        @ValueSource(strings = {"2147483649", "9999999999999999"})
        @DisplayName("입력값이 정수 범위를 초과하면 예외를 던진다")
        void given_OutOfBoundsIntegerRangeInput_when_validateIntegerRange_expect_throwException(String input) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> CommonValidator.validateIntegerRange(input))
                    .withMessage(CommonErrorMessage.INTEGER_OVERFLOW.getMessage());
        }

    }
}
