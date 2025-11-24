package lotto.message;

public interface Message {

    String NEWLINE = "\n";

    String getMessage();

    default String prependNewLineToMessage() {
        return NEWLINE + getMessage();
    }

    default String format(Object... args) {
        return String.format(getMessage(), args);
    }
}
