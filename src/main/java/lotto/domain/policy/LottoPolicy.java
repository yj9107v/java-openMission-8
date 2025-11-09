package lotto.domain.policy;

import lotto.message.developer.DeveloperErrorMessage;

public final class LottoPolicy {

    private LottoPolicy() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(LottoPolicy.class.getName()));
    }

    public static final int LOTTO_PRICE = 1_000;
    public static final int MAX_PURCHASE_AMOUNT = 20_000;
    public static final int NUMBER_COUNT = 6;
    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 45;
}
