package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.message.developer.DeveloperErrorMessage;

public class LottoResult {

    private final Map<Rank, Integer> result = new EnumMap<>(Rank.class);
    private static final int PERCENT = 100;

    private LottoResult(List<Rank> ranks) {
        validateNotNullOrEmpty(ranks);

        for (Rank r : Rank.values()) {
            result.put(r, 0);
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
        ranks.forEach(r -> result.put(r, result.get(r) + 1));
    }

    public List<String> toDisplayWinningStatistics() {
        return List.copyOf(result.entrySet().stream()
                .filter(e -> e.getKey().isWinning())
                .map(e -> e.getKey().format(e.getValue()))
                .toList());
    }

    public double calculateProfitRate(PurchaseAmount purchaseAmount) {
        return (double) calculateTotalPrize() / purchaseAmount.value() * PERCENT;
    }

    private int calculateTotalPrize() {
        return result.entrySet().stream()
                .mapToInt(e -> e.getKey().getPrize() * e.getValue())
                .sum();
    }

}
