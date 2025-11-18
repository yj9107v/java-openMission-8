package lotto.domain;

import java.util.List;
import java.util.stream.Stream;
import lotto.message.developer.DeveloperErrorMessage;

public class LottoMachine {

    private final LottoNumberGenerator generator;

    private LottoMachine(LottoNumberGenerator generator) {
        validateNotNull(generator);
        this.generator = generator;
    }

    public static LottoMachine withGenerator(LottoNumberGenerator generator) {
        return new LottoMachine(generator);
    }

    public List<Lotto> issueTickets(int ticketCount) {
        return Stream.generate(this::issue)
                .limit(ticketCount)
                .toList();
    }

    private void validateNotNull(LottoNumberGenerator generator) {
        if (generator == null) {
            throw new IllegalArgumentException(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }

    private Lotto issue() {
        return Lotto.of(generator.generate());
    }
}
