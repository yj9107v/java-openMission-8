package lotto.view;

import java.util.List;

public class OutputView {

    public void print(String message) {
        System.out.println(message);
    }

    public void printLines(List<String> lines) {
        lines.forEach(System.out::println);
    }
}
