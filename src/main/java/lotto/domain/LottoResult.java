package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.message.developer.DeveloperErrorMessage;

public class LottoResult {

    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    private LottoResult(List<Rank> ranks) {
        validateNotNullOrEmpty(ranks);

        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }

        increment(ranks);
    }

    public static LottoResult of(List<Rank> ranks) {
        return new LottoResult(ranks);
    }

    private void validateNotNullOrEmpty(List<Rank> ranks) {
        if (ranks == null || ranks.isEmpty()) {
            throw new IllegalArgumentException(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }

    private void increment(List<Rank> ranks) {
        ranks.forEach(r -> counts.put(r, counts.get(r) + 1));
    }

    public List<String> toDisplayWinningStatistics() {
        return counts.entrySet().stream()
                .filter(entry -> entry.getKey().isWinning())
                .map(entry -> entry.getKey().format(entry.getValue()))
                .toList();
    }

}
