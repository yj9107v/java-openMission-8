package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.ArrayList;
import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class LottoResultTest {

    @Nested
    @DisplayName("LottoResult 생성 검증")
    class createInstanceTest {

        private final List<Rank> ranks = List.of(Rank.FIRST, Rank.SECOND, Rank.FIFTH, Rank.FIFTH);

        @Test
        @DisplayName("올바른 값이 전달되면 LottoResult 객체를 생성한다")
        void given_validRankList_when_of_then_createInstance() {
            assertThat(LottoResult.of(ranks)).isNotNull();
        }

        @Test
        @DisplayName("null이 전달되면 예외를 던진다")
        void given_nullArgument_when_of_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> LottoResult.of(null))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }

        @Test
        @DisplayName("빈 리스트가 전달되면 예외를 던진다")
        void given_emptyList_when_of_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> LottoResult.of(new ArrayList<>()))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }
}
