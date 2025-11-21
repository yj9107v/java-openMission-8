package lotto.domain;

import java.util.List;
import java.util.Objects;
import lotto.domain.policy.LottoPolicy;
import lotto.message.developer.DeveloperErrorMessage;
import lotto.message.user.LottoErrorMessage;

public class Lotto {

    private static final class LottoValidator {

        private LottoValidator(List<Integer> numbers) {
            throw new AssertionError(
                    DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(LottoValidator.class.getName()));
        }

        public static void validate(List<Integer> numbers) {
            validateNotNullOrEmpty(numbers);
            validateCount(numbers);
            validateNoDuplicate(numbers);
            validateRange(numbers);
        }

        private static void validateNotNullOrEmpty(List<Integer> numbers) {
            if (numbers == null || numbers.isEmpty()) {
                throw new IllegalArgumentException(DeveloperErrorMessage.NULL_VALUE.getMessage());
            }
        }

        private static void validateCount(List<Integer> numbers) {
            if (numbers.size() != LottoPolicy.NUMBER_COUNT) {
                throw new IllegalArgumentException(LottoErrorMessage.INVALID_NUMBER_COUNT.getMessage());
            }
        }

        private static void validateNoDuplicate(List<Integer> numbers) {
            if (numbers.stream().distinct().count() != LottoPolicy.NUMBER_COUNT) {
                throw new IllegalArgumentException(LottoErrorMessage.DUPLICATED_NUMBER.getMessage());
            }
        }

        private static void validateRange(List<Integer> numbers) {
            if (numbers.stream()
                    .anyMatch(number -> (number < LottoPolicy.MIN_NUMBER) || (number > LottoPolicy.MAX_NUMBER))) {
                throw new IllegalArgumentException(LottoErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
            }
        }
    }

    private final List<Integer> numbers;

    private Lotto(List<Integer> numbers) {
        LottoValidator.validate(numbers);
        this.numbers = List.copyOf(numbers);
    }

    public static Lotto of(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    public int countMatchWith(Lotto winningLotto) {
        return (int) numbers.stream()
                .filter(winningLotto::isContain)
                .count();
    }

    public boolean isContain(int number) {
        return numbers.contains(number);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Lotto lotto = (Lotto) object;
        return Objects.equals(numbers, lotto.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
    
}
