package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class RankTest {

    @Nested
    @DisplayName("Rank 일치 개수 및 보너스 번호 여부로 등수를 계산")
    class ofTest {

        @Test
        @DisplayName("6개 일치하면 FIRST를 반환한다")
        void given_match6_when_of_then_returnsFirst() {
            int matchCount = 6;
            boolean bonusMatched = false;

            assertThat(Rank.of(matchCount, bonusMatched)).isEqualTo(Rank.FIRST);
        }

        @Test
        @DisplayName("5개 일치 및 보너스 번호도 일치하면 SECOND를 반환한다")
        void given_match5AndBonusNumberIsTrue_when_of_then_returnsSecond() {
            int matchCount = 5;
            boolean bonusMatched = true;

            assertThat(Rank.of(matchCount, bonusMatched)).isEqualTo(Rank.SECOND);
        }

        @Test
        @DisplayName("5개 일치 및 보너스 번호는 일치하지 않으면 THIRD를 반환한다")
        void given_match5AndBonusNumberIsFalse_when_of_then_returnsThird() {
            int matchCount = 5;
            boolean bonusMatched = false;

            assertThat(Rank.of(matchCount, bonusMatched)).isEqualTo(Rank.THIRD);
        }

        @Test
        @DisplayName("4개 일치하면 FOURTH를 반환한다")
        void given_match4_when_of_then_returnsFourth() {
            int matchCount = 4;
            boolean bonusMatched = false;

            assertThat(Rank.of(matchCount, bonusMatched)).isEqualTo(Rank.FOURTH);
        }

        @Test
        @DisplayName("3개 일치하면 FIFTH를 반환한다")
        void given_match3_when_of_then_returnsFifth() {
            int matchCount = 3;
            boolean bonusMatched = false;

            assertThat(Rank.of(matchCount, bonusMatched)).isEqualTo(Rank.FIFTH);
        }

        @ParameterizedTest(name = "[{index}] matchCount: {0} -> MISS 반환")
        @ValueSource(ints = {0, 1, 2})
        @DisplayName("3개 미만은 MISS 반환한다")
        void given_lessThan3_when_of_then_returnsMiss(int matchCount) {
            boolean bonusMatched = false;

            assertThat(Rank.of(matchCount, bonusMatched)).isEqualTo(Rank.MISS);
        }

    }

    @Nested
    @DisplayName("Rank MISS 여부 확인")
    class isWinningTest {

        @Test
        @DisplayName("Rank가 MISS가 아니면 true를 반환한다")
        void given_notMiss_when_isWinning_then_true() {
            assertThat(Rank.FIRST.isWinning()).isTrue();
        }

        @Test
        @DisplayName("Rank가 MISS라면 false를 반환한다")
        void given_Miss_when_isWinning_then_false() {
            assertThat(Rank.MISS.isWinning()).isFalse();
        }
    }
}
