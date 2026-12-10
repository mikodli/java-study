package day22;

import java.util.*;

class Test7 {

    static class Repository<T> {

        private List<Object> items = new ArrayList<>();

        public void save(Object item) {
            items.add(item);
        }

        @SuppressWarnings("unchecked")
        public T find(int index) {
            return (T) items.get(index);
        }
    }

    public static void main(String[] args) {

        Repository<String> repository =
            new Repository<>();

        repository.save("R01");
        repository.save("R02");

        // TODO 1:
        // 다음 코드는 현재 Repository에서
        // 컴파일 가능한지 확인
        repository.save(100);

        // TODO 2:
        // 저장된 0번 요소를 String으로 받아 출력

        try {

            // TODO 3:
            // 저장된 2번 요소를 String으로 받아 출력

        } catch (ClassCastException e) {

            System.out.println("TYPE_ERROR");
        }
    }
    
    /*
    
     */
    
}