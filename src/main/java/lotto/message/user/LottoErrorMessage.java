package lotto.message.user;

import lotto.message.Message;

public enum LottoErrorMessage implements Message {

    INVALID_PURCHASE_UNIT("[ERROR] 로또 구입금액은 1,000원 단위로 입력해야 합니다."),
    EXCEED_MAX_PURCHASE_AMOUNT("[ERROR] 로또 구입금액은 1인당 최대 20,000원입니다."),
    INVALID_NUMBER_COUNT("[ERROR] 로또 번호는 6개여야 합니다."),
    DUPLICATED_NUMBER("[ERROR] 로또 번호는 중복될 수 없습니다."),
    OUT_OF_RANGE_NUMBER("[ERROR] 로또 번호는 1부터 45 사이여야 합니다."),
    BONUS_NUMBER_DUPLICATED_WITH_WINNING("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
