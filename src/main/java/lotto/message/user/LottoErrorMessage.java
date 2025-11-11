package lotto.message.user;

public enum LottoErrorMessage {

    INVALID_PURCHASE_UNIT("[ERROR] 로또 구입금액은 1,000원 단위로 입력해야 합니다."),
    EXCEED_MAX_PURCHASE_AMOUNT("[ERROR] 로또 구입금액은 1인당 최대 20,000원입니다.");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
