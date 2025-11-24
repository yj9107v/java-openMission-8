package lotto;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.infra.MissionUtilsLottoNumberGenerator;
import lotto.message.user.InputMessage;
import lotto.message.user.OutputMessage;
import lotto.parser.InputParser;
import lotto.common.retry.RetryExecutor;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();

        LottoTickets lottoTickets = getLottoTickets(createLottoMachine(), getTicketCount(purchaseAmount));

        printLottoPurchased(lottoTickets.size(), lottoTickets.toDisplayTickets());

        WinningNumbers winningNumbers = getWinningNumbers();

        BonusNumber bonusNumber = getBonusNumber(winningNumbers);

        LottoResult lottoResult = getLottoResult(lottoTickets, winningNumbers, bonusNumber);

        printWinningStatistics(lottoResult.toDisplayWinningStatistics());

        printProfitRate(getProfitRate(lottoResult, purchaseAmount));
    }

    // 비즈니스 메서드

    private PurchaseAmount getPurchaseAmount() {
        return RetryExecutor.retryUntilValid(() -> {
            String rawPurchaseAmount = getUserInput(InputMessage.ASK_PURCHASE_AMOUNT.getMessage());
            int purchaseAmount = parseIntStrict(rawPurchaseAmount);
            return PurchaseAmount.of(purchaseAmount);
        });
    }
    private LottoTickets getLottoTickets(LottoMachine lottoMachine, int ticketCount) {
        return LottoTickets.of(lottoMachine.issueTickets(ticketCount));
    }

    private LottoMachine createLottoMachine() {
        return LottoMachine.withGenerator(new MissionUtilsLottoNumberGenerator());
    }

    private int getTicketCount(PurchaseAmount purchaseAmount) {
        return purchaseAmount.toTicketCount();
    }

    private void printLottoPurchased(int ticketCount, List<String> lottoTickets) {
        printLottoResult(OutputMessage.PURCHASE_COUNT_MESSAGE.format(ticketCount));
        printLottoResult(lottoTickets);
    }

    private WinningNumbers getWinningNumbers() {
        return RetryExecutor.retryUntilValid(() -> {
            String rawWinningNumbers = getUserInput(InputMessage.WINNING_NUMBERS.getMessage());
            List<Integer> winningNumbers = parseWinningNumbers(rawWinningNumbers);
            return WinningNumbers.of(winningNumbers);
        });
    }

    private List<Integer> parseWinningNumbers(String rawWinningNumbers) {
        return InputParser.parseDelimitedToIntegersStrict(rawWinningNumbers);
    }

    private BonusNumber getBonusNumber(WinningNumbers winningNumbers) {
        return RetryExecutor.retryUntilValid(() -> {
            String rawBonusNumber = getUserInput(InputMessage.BONUS_NUMBER.getMessage());
            int bonusNumber = parseIntStrict(rawBonusNumber);
            return BonusNumber.of(winningNumbers, bonusNumber);
        });
    }

    private LottoResult getLottoResult(LottoTickets lottoTickets, WinningNumbers winningNumbers,
                                       BonusNumber bonusNumber) {
        return LottoResult.of(getRanks(lottoTickets, winningNumbers, bonusNumber));
    }

    private static List<Rank> getRanks(LottoTickets lottoTickets, WinningNumbers winningNumbers,
                                       BonusNumber bonusNumber) {
        return lottoTickets.evaluateRanks(winningNumbers, bonusNumber);
    }

    private void printWinningStatistics(List<String> winningStatistics) {
        printLottoResult(OutputMessage.WINNING_STATISTICS_MESSAGE.getMessage());
        printLottoResult(OutputMessage.SEPARATOR.getMessage());
        printLottoResult(winningStatistics);
    }

    private double getProfitRate(LottoResult lottoResult, PurchaseAmount purchaseAmount) {
        return lottoResult.calculateProfitRate(purchaseAmount);
    }

    private void printProfitRate(double profitRate) {
        printLottoResult(OutputMessage.PROFIT_RATE_MESSAGE.format(profitRate));
    }

    // 공통 메서드
    private String getUserInput(String inputGuideMessage) {
        return inputView.askUserInput(inputGuideMessage);
    }

    private int parseIntStrict(String input) {
        return InputParser.parseIntStrict(input);
    }

    private void printLottoResult(String message) {
        outputView.print(message);
    }

    private void printLottoResult(List<String> message) {
        outputView.printLines(message);
    }
}
