package lotto.infra;

import java.util.List;
import lotto.domain.LottoNumberGenerator;

public class FakeLottoNumberGenerator implements LottoNumberGenerator {
    @Override
    public List<Integer> generate() {
        return List.of(1, 2, 3, 4, 5, 6);
    }
}
