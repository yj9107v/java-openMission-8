package lotto;

import lotto.domain.PurchaseAmount;
import lotto.message.user.InputMessage;
import lotto.utils.ParseUtils;
import lotto.utils.ReInputUtils;
import lotto.view.InputView;

public class LottoController {

    private final InputView inputView;

    public LottoController(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();
    }

    private PurchaseAmount getPurchaseAmount() {
        return ReInputUtils.retryUntilValid(() -> {
            String rawPurchaseAmount = getRawPurchaseAmount();
            int purchaseAmount = parsePurchaseAmount(rawPurchaseAmount);
            return PurchaseAmount.of(purchaseAmount);
        });
    }

    private String getRawPurchaseAmount() {
        return inputView.askUserInput(InputMessage.ASK_PURCHASE_AMOUNT.getMessage());
    }

    public int parsePurchaseAmount(String rawPurchaseAmount) {
        return ParseUtils.parseIntStrict(rawPurchaseAmount);
    }
}
