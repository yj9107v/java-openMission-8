package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.ArrayList;
import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class LottoTicketsTest {

    @Nested
    @DisplayName("LottoTickets 생성 시 null 값이 전달되면 예외를 던진다")
    class NullValueTest {

        @Test
        @DisplayName("LottoTickets.of()에 null이 전달되면 예외를 던진다")
        void given_nullList_when_of_then_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> LottoTickets.of(null))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }

    @Nested
    @DisplayName("LottoTickets 방어적 복사/내부 리스트 불변성 테스트")
    class ImmutabilityTest {

        private static final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);

        @Test
        @DisplayName("외부에서 원본 리스트를 변경해도 LottoTickets 객체 내부 상태는 변하지 않는다")
        void given_externalListModified_when_modifyList_then_internalListRemainsUnchanged() {
            List<Lotto> original = new ArrayList<>(List.of(Lotto.of(VALID_NUMBERS)));
            LottoTickets lottoTickets = LottoTickets.of(original);

            original.add(Lotto.of(VALID_NUMBERS));

            assertThat(lottoTickets.values()).hasSize(1);
        }

        // 반환 리스트가 없음
    }
}
