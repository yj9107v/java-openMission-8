package lotto.parser;

import static org.assertj.core.api.Assertions.*;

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
        @DisplayName("올바른 숫자 문자열이면 정수로 변환되어 반환된다")
        void given_validNumeric_when_parseIntStrict_expect_returnParsedInteger() {
            String rawValidInput = "20000";

            int validInput = InputParser.parseIntStrict(rawValidInput);

            assertThat(validInput).isEqualTo(20000);
        }

        @ParameterizedTest(name = "[{index}] input=\"{0}\" -> 예외 발생")
        @NullAndEmptySource
        @ValueSource(strings = {" ", "\t", "\n", "0", "01", "-1", "1 2", "2147483649", "9999999999999999"})
        @DisplayName("잘못된 숫자 형식/범위면 예외를 던진다")
        void given_invalidNumeric_when_parseIntStrict_expect_throwException(String input) {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> InputParser.parseIntStrict(input))
                    .withMessageContaining("[ERROR]");
        }

    }
}
