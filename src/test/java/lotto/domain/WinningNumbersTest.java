package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class WinningNumbersTest {

    @Nested
    @DisplayName("WinningNumbers 생성 검증")
    class createInstanceTest {

        private static final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);

        @Test
        @DisplayName("올바른 값이 전달되면 WinningNumbers 객체를 생성한다")
        void given_validWinningNumbers_when_of_then_createInstance() {
            WinningNumbers winningNumbers = WinningNumbers.of(VALID_NUMBERS);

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

}
