package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class LottoTicketsTest {

    private static final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
    private final Lotto validLotto = Lotto.of(VALID_NUMBERS);
    private final LottoTickets validLottoTickets = LottoTickets.of(List.of(validLotto));

    @Nested
    @DisplayName("LottoTickets 생성 검증")
    class createInstanceTest {

        @Test
        @DisplayName("올바른 값이 전달되면 LottoTickets 객체를 생성한다")
        void given_validLottoTickets_when_of_then_createInstance() {
            assertThat(validLottoTickets).isNotNull();
            assertThat(validLottoTickets.size()).isEqualTo(1);
        }

        @Test
        @DisplayName("null이 전달되면 예외를 던진다")
        void given_nullArgument_when_of_then_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> LottoTickets.of(null))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }

        @Test
        @DisplayName("빈 리스트가 전달되면 예외를 던진다")
        void given_emptyList_when_of_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> LottoTickets.of(new ArrayList<>()))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }

    @Nested
    @DisplayName("LottoTickets 방어적 복사/내부 리스트 불변성 테스트")
    class ImmutabilityTest {

        @Test
        @DisplayName("생성 시 전달된 리스트를 수정해도 LottoTickets 내부 상태는 변경되지 않는다")
        void given_externalListModified_when_originalListChanged_then_internalStateIsUnchanged() {
            List<Lotto> original = new ArrayList<>(List.of(validLotto));
            LottoTickets lottoTickets = LottoTickets.of(original);

            original.add(validLotto);

            int expect = 1;
            assertThat(lottoTickets.size()).isEqualTo(expect);
        }
        
        // 반환 메서드 없음

    }

    @Nested
    @DisplayName("LottoTickets 당첨 결과를 계산 및 수정 불가")
    class EvaluateRanksTest {

        private static final int VALID_BONUS_NUMBER = 7;
        private final WinningNumbers winningNumbers = WinningNumbers.of(VALID_NUMBERS);
        private final BonusNumber bonusNumber = BonusNumber.of(winningNumbers, VALID_BONUS_NUMBER);


        @Test
        @DisplayName("발행된 로또 티켓들을 당첨 번호 및 보너스 번호와 비교해 당첨 결과를 반환한다")
        void given_winningAndBonusNumber_when_evaluateRanks_then_returnsRanks() {
            int expectSize = 1;
            assertThat(validLottoTickets.evaluateRanks(winningNumbers, bonusNumber))
                    .isNotNull()
                    .hasSize(expectSize)
                    .containsExactly(Rank.FIRST);
        }

        @Test
        @DisplayName("당첨 결과를 반환한 외부 리스트는 수정할 수 없다")
        void given_ranks_when_evaluateRanks_then_returnedListIsUnmodifiable() {
            List<Rank> returnRanks = validLottoTickets.evaluateRanks(winningNumbers, bonusNumber);

            Rank extraValue = Rank.FIRST;

            assertThatThrownBy(() -> returnRanks.add(extraValue))
                    .isInstanceOf(UnsupportedOperationException.class);
        }
    }
}
