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

    private static final Lotto VALID_LOTTO = Lotto.of(List.of(1, 2, 3, 4, 5, 6));

    @Nested
    @DisplayName("LottoTickets 생성 검증")
    class createInstanceTest {

        @Test
        @DisplayName("올바른 값이 전달되면 LottoTickets 객체를 생성한다")
        void given_validLottoTickets_when_of_then_createInstance() {
            LottoTickets lottoTickets = LottoTickets.of(List.of(VALID_LOTTO));

            assertThat(lottoTickets).isNotNull();
            assertThat(lottoTickets.values().size()).isEqualTo(1);
        }

        @Test
        @DisplayName("null이 전달되면 예외를 던진다")
        void given_nullArgument_when_of_then_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> LottoTickets.of(null))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }

    @Nested
    @DisplayName("LottoTickets 방어적 복사/내부 리스트 불변성 테스트")
    class ImmutabilityTest {

        @Test
        @DisplayName("생성 시 전달된 리스트를 수정해도 LottoTickets 내부 상태는 변경되지 않는다")
        void given_externalListModified_when_originalListChanged_then_internalStateIsUnchanged() {
            List<Lotto> original = new ArrayList<>(List.of(VALID_LOTTO));
            LottoTickets lottoTickets = LottoTickets.of(original);

            original.add(VALID_LOTTO);

            assertThat(lottoTickets.values()).containsExactly(VALID_LOTTO);
        }

        @Test
        @DisplayName("values()가 반환한 외부 리스트는 수정할 수 없다")
        void given_lottoTickets_when_values_then_returnedListIsUnmodifiable() {
            LottoTickets lottoTickets = LottoTickets.of(List.of(VALID_LOTTO));

            List<Lotto> returnTickets = lottoTickets.values();

            assertThatThrownBy(() -> returnTickets.add(VALID_LOTTO))
                    .isInstanceOf(UnsupportedOperationException.class);
        }
    }
}
