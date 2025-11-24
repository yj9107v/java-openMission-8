package lotto.parser;

import static org.assertj.core.api.Assertions.*;

import lotto.message.user.ParserErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class InputParserTest {

    @Nested
    @DisplayName("입력값을 검증 후 정수 변환 및 반환")
    class ParseIntStrict {

        @Test
        @DisplayName("입력값이 올바른 숫자 문자열이면 정수로 변환되어 반환된다")
        void given_validNumericInput_when_parseIntStrict_expect_returnParsedInteger() {
            String rawValidInput = "20000";

            int validInput = InputParser.parseIntStrict(rawValidInput);

            assertThat(validInput).isEqualTo(20000);
        }

        @ParameterizedTest(name = "[{index}] input=\"{0}\" → 예외 발생")
        @NullAndEmptySource
        @ValueSource(strings = {" ", "\t", "\n"})
        @DisplayName("입력값이 비어있거나 공백이면 예외를 던진다")
        void given_emptyInput_when_validateBlank_expect_throwException(String input) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> InputParser.parseIntStrict(input))
                    .withMessage(ParserErrorMessage.INPUT_EMPTY.getMessage());
        }

        @ParameterizedTest(name = "[{index}] input=\"{0}\" → 예외 발생")
        @ValueSource(strings = {"0", "01", "-1", "1 2"})
        @DisplayName("입력값이 잘못된 숫자(0, 0으로 시작하는 숫자, 음수, 공백 섞인 숫자)인 경우 예외를 던진다")
        void given_invalidNumericInput_when_validateNumericStrict_expect_throwException(String input) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> InputParser.parseIntStrict(input))
                    .withMessage(ParserErrorMessage.NOT_STRICT_NUMERIC.getMessage());
        }

        @ParameterizedTest(name = "[{index}] input=\"{0}\" → 예외 발생")
        @ValueSource(strings = {"2147483649", "9999999999999999"})
        @DisplayName("입력값이 정수 범위를 초과하면 예외를 던진다")
        void given_OutOfBoundsIntegerRangeInput_when_validateIntegerRange_expect_throwException(String input) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> InputParser.parseIntStrict(input))
                    .withMessage(ParserErrorMessage.INTEGER_OVERFLOW.getMessage());
        }

    }
}
