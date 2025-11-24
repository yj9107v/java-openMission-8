package lotto.infra;

import static lotto.domain.policy.LottoPolicy.*;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.LottoNumberGenerator;

public class MissionUtilsLottoNumberGenerator implements LottoNumberGenerator {

    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, NUMBER_COUNT)
                .stream()
                .sorted()
                .toList();
    }
}
