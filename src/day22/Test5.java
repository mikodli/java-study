package day22;

import java.util.*;

class Test5 {

    static class Storage<T> {

        // 코드 A
        private T item;

        // 코드 B
        // private static T shared;

        // 코드 C
        // private T newItem = new T();

        // 코드 D
        // private T[] items = new T[10];

        // 코드 E
        private T[] references;
        
        // 코드 F
        private List<T> list = new ArrayList<>();

        public void setItem(T item) {
            this.item = item;
        }

        public T getItem() {
            return item;
        }
    }

    public static void main(String[] args) {

        // TODO 1:
        // Storage<String> 객체 생성
    	Storage<String> storage = new Storage<>();

        // TODO 2:
        // "Reservation" 저장
    	storage.setItem("Reservation");

        // TODO 3:
        // 저장된 값 출력
    	System.out.println(storage.getItem());
    }
    
    /*
    
	1. 코드 A~F 각각 컴파일 가능한지 판단해라.
	A 가능
	B 컴파일 오류
	C 컴파일 오류
	D 컴파일 오류
	
	2. 코드 B에서 클래스의 타입 변수 T를 static 필드에 사용할 수 없는 이유는?
	static 변수는 클래스 변수로 타입변수 T를 사용할 수 없기 때문
	왜냐하면 호출할때 타입이 정해지는데 클래스 변수는 생성될 때 타입이 정해져야하기 때문
	
	3. 코드 C의 new T()가 허용되지 않는 이유는?
	지네릭의 타입변수 T는 생성자를 생성할 수 없음
	
	4. 코드 D의 new T[10]이 허용되지 않는 이유는?
	지네릭의 타입변수 T는 배열 생성에 사용할 수 없음
	
	5. 코드 E의 T[] references 선언은 왜 가능한가?
	지네릭의 타입변수 T는 배열 선언은 가능함.
	
	6. 코드 F의 new ArrayList<>()는 왜 가능한가?
	가능하니까?
	
	7. TODO 1~3을 구현하고 출력 결과를 작성해라.
	Reservation
	
	8. 다음 코드가 가능한지 판단해라.
	
	Storage<int> storage = new Storage<>();
	불가능함
	Storage<Integer> storage = new Storage<>();
	

    
     */
    
}