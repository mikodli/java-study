package day25;

import java.util.*;

public class Day25Demo {

    static class Box<T> {

        private final T value;

        Box(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    static class NumberBox<T extends Number> {

        private final T value;

        NumberBox(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    static <T> List<T> checkedCopy(
            List<?> source,
            Class<T> type) {

        List<T> result = new ArrayList<>();

        for (Object value : source) {
            result.add(type.cast(value));
        }

        return result;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {

        Box<String> textBox = new Box<>("R01");
        Box<Integer> numberBox = new Box<>(100);

        // 런타임 클래스 비교
        System.out.println(
            textBox.getClass() == numberBox.getClass()
        );

        System.out.println(textBox.get());

        // 상한 타입 Number 사용
        System.out.println(
            new NumberBox<Integer>(100)
                .get().doubleValue()
        );

        // Raw Type으로 타입 안정성 우회
        List<String> names = new ArrayList<>();
        names.add("Kim");

        List raw = names;
        raw.add(100);

        System.out.println(
            raw.get(1).getClass().getSimpleName()
        );

        try {
            String value = names.get(1);
            System.out.println(value);

        } catch (ClassCastException e) {
            System.out.println("TYPE_ERROR");
        }

        // 런타임 요소 검증
        Object payload =
            Arrays.<Object>asList("R01", "R02");

        if (payload instanceof List<?>) {

            List<?> unknown = (List<?>) payload;

            List<String> safe =
                checkedCopy(unknown, String.class);

            System.out.println(safe);
        }
    }
    
}