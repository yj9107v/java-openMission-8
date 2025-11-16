package lotto.view;

import java.util.List;
import lotto.domain.Lotto;

public class OutputView {

    public void printUserResult(String message) {
        System.out.println(message);
    }

    public void printLottoTickets(List<Lotto> tickets) {
        tickets.forEach(System.out::println);
    }
}
