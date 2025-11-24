package lotto.domain;

import java.util.List;
import lotto.message.developer.DeveloperErrorMessage;

public class LottoTickets {

    private final List<Lotto> tickets;

    private LottoTickets(List<Lotto> tickets) {
        validateNotNullOrEmpty(tickets);
        this.tickets = List.copyOf(tickets);
    }

    public static LottoTickets of(List<Lotto> tickets) {
        return new LottoTickets(tickets);
    }

    private void validateNotNullOrEmpty(List<Lotto> tickets) {
        if (tickets == null || tickets.isEmpty()) {
            throw new IllegalArgumentException(DeveloperErrorMessage.NULL_VALUE.getMessage());
        }
    }

    public List<Rank> evaluateRanks(WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        return List.copyOf(tickets.stream()
                .map(ticket -> Rank.of(
                        ticket.countMatchWith(winningNumbers.numbers()),
                        ticket.isContain(bonusNumber.number())
                ))
                .toList());
    }

    public int size() {
        return tickets.size();
    }

    public List<String> toDisplayTickets() {
        return List.copyOf(tickets.stream().map(Lotto::toString).toList());
    }

}
