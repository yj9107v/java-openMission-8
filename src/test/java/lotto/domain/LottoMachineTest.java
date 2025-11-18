package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import lotto.infra.FakeLottoNumberGenerator;
import lotto.message.developer.DeveloperErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class LottoMachineTest {

    @Nested
    @DisplayName("LottoMachine 생성 시 null 값이 전달되면 예외를 던진다")
    class NullValueTest {

        @Test
        @DisplayName("LottoMachine.withGenerator()에 null이 전달되면 예외를 던진다")
        void given_nullGenerator_when_withGenerator_then_throwException() {
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> LottoMachine.withGenerator(null))
                    .withMessage(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }
    
    @Nested
    @DisplayName("LottoMachine 로또 티켓이 발행이 잘 되는지 테스트")
    class SuccessIssueTicket {

        private LottoMachine lottoMachine;

        @BeforeEach
        void setUp() {
            lottoMachine = LottoMachine.withGenerator(new FakeLottoNumberGenerator());
        }

        @Test
        @DisplayName("요청한 개수만큼 로또 티켓을 발행한다")
        void given_ticketCount_when_issueTickets_then_correctNumberIssued() {
            int ticketCount = 4;

            List<Lotto> lottoTickets = lottoMachine.issueTickets(ticketCount);

            assertThat(lottoTickets).hasSize(ticketCount);
        }

        @Test
        @DisplayName("FakeLottoNumberGenerator로 발행된 티켓은 예상한 번호를 가진다")
        void given_fakeLottoNumberGenerator_when_issueTickets_then_equalsExpectedNumbers() {
            List<Lotto> lottoTickets = lottoMachine.issueTickets(1);

            Lotto expected = Lotto.of(List.of(1, 2, 3, 4, 5, 6));
            assertThat(lottoTickets.getFirst()).isEqualTo(expected);
        }
    }

}
