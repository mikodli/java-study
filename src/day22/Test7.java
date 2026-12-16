package day22;

import java.util.*;

class Test7 {

    static class Repository<T> {

        private List<T> items = new ArrayList<>();

        public void save(T item) {
            items.add(item);
        }

        @SuppressWarnings("unchecked")
        public T find(int index) {
            return items.get(index);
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
       // repository.save(100);

        // TODO 2:
        // 저장된 0번 요소를 String으로 받아 출력
        
        String indexZero = repository.find(0);
        System.out.println(indexZero);
        
        try {
            // TODO 3:
            // 저장된 2번 요소를 String으로 받아 출력
        	String indexSecond = repository.find(2);
            System.out.println(indexZero);
        	
        } catch (ClassCastException e) {

            System.out.println("TYPE_ERROR");
        }
    }
    
    /*
    요구사항
	Repository<String>에는 String만 저장할 수 있어야 함
	
	잘못된 타입을 저장하는 코드는 실행 중 예외가 발생하는 것이 아니라 컴파일 시점에 오류로 확인되어야 함
	
	또한 데이터를 조회할 때 개발자가 불필요한 명시적 형변환을 작성하지 않아야 함
	
	답할 것:
	1. 현재 코드의 repository.save(100)은 컴파일 가능한가? 이유는?
	컴파일이 가능 왜냐하면 save 메서드의 매개변수 타입이 Object로 정의했기 때문
	
	2. 현재 코드에서 find(2) 결과를 String으로 받을 때 발생할 수 있는 예외는?
	ClassCastException
	
	3. List<Object>와 save(Object item) 설계가 요구사항에 맞지 않는 이유는?
	repository.save(100)이 잘못된 타입을 저장하는 코드는 실행 중 예외가 발생하는 것이 아니라 컴파일 시점에 오류로 확인되어야 함 맞지 않기 때문
	
	4. Repository<T>의 items, save(), find()를 지네릭 타입 T를 활용하도록 수정해라.
	
	
	5. 수정 후 Repository<String>에 save(100)을 호출하면 어떤 결과가 발생하는가?
	컴파일 에러 발생함
	
	6. 수정한 Repository에서 find()의 반환값을 명시적 형변환 없이 String 변수에 저장하는 코드를 작성해라.
	
	
	7. Java 지네릭스에서 컴파일 시점 타입 안정성과 런타임 형변환 예외의 차이를 이번 사례로 설명해라.
    설명을 못하겠음
    
    */
    
}