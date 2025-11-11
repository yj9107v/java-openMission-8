package lotto.utils;

import java.util.function.Supplier;
import lotto.message.developer.DeveloperErrorMessage;

public final class ReInputUtils {

    private ReInputUtils() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(ReInputUtils.class.getName()));
    }

    public static <T> T retryUntilValid(Supplier<T> supplier) {
        do {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
    }
}
