package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.ArrayList;
import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class LottoResultTest {

    private final List<Rank> ranks = List.of(Rank.FIRST, Rank.SECOND, Rank.FIFTH, Rank.FIFTH);

    @Nested
    @DisplayName("LottoResult 생성 검증")
    class createInstanceTest {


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

    @Nested
    @DisplayName("LottoResult 총 상금 계산")
    class CalculateTotalPrizeTest {

        @Test
        @DisplayName("로또 결과의 총 상금을 계산한다")
        void given_lottoResult_when_calculateTotalPrize_then_totalPrize() {
            LottoResult lottoResult = LottoResult.of(ranks);

            int expect = 2_030_010_000; // 1등 1개, 2등 1개, 5등 2개 -> total: 20억3천1만원
            assertThat(lottoResult.calculateTotalPrize()).isEqualTo(expect);
        }
    }
}
