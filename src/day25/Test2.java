package day25;

class Test2 {

    // TODO 1:
    // Box<T> 클래스 구현
    //
    // private final T value 필드
    // T를 받는 생성자
    // T를 반환하는 get() 메서드

	static class Box<T>{
		
		private final T value;
		
		Box(T value){
			this.value = value;
		}
		
		T get() {
			return value;
		}
	}
	
    // TODO 2:
    // NumberBox<T extends Number> 클래스 구현
    //
    // private final T value 필드
    // T를 받는 생성자
    // T를 반환하는 get() 메서드
	static class NumberBox<T extends Number>{
		private final T value;
		
		NumberBox(T value){
			this.value = value;
		}
		
		T get() {
			return value;
		}
	}
	
	
    public static void main(String[] args) {

        // TODO 3:
        // Box<String> text 생성, 값 "R01"
        // Box<Integer> count 생성, 값 100
        // NumberBox<Integer> number 생성, 값 30
    	Box<String> text = new Box<>("R01");
    	Box<Integer> count = new Box<>(100);
    	
    	NumberBox<Integer> number = new NumberBox<>(30);
    	
        // TODO 4:
        // text.getClass() == count.getClass()
        // 결과 출력
    	System.out.println(text.getClass() == count.getClass());
    	
    	
        // TODO 5:
        // text.get() 출력
        // count.get() 출력
    	System.out.println(text.get());
    	System.out.println(count.get());
    	
        // TODO 6:
        // number.get().doubleValue() 출력
    	System.out.println(number.get().doubleValue());
    	
    }
    
    /*

	1. TODO 1~6을 구현해라. (11점)
	
	2. 출력 결과 4줄을 작성해라. (3점)
	true
	R01
	100
	30.0

	3. Box<String>과 Box<Integer>가 서로 다른 객체인데도 getClass() 비교 결과가 같은 이유는 무엇인가? (2점)
	다른 객체이지만 런타임 클래스는 Box로 같음
	
	4. 타입 소거 후 다음 두 메서드의 JVM 반환 타입을 각각 작성해라. (2점)
	class Box<T> {
	    T get() {}
	}
	- Object
	
	class NumberBox<T extends Number> {
	    T get() {  }
	}
	- Number
	
	
	5. Box<T>의 T는 왜 Object로, NumberBox<T extends Number>의 T는 왜 Number로 처리되는지 설명해라. (2점)
	상한 없는 T는 Object로 치환 
	상한 있는 T는 상한으로 치환하기 때문
	
	주의: 4번은 타입 소거의 개념을 묻는 문제야. javap이나 리플렉션을 직접 사용할 필요는 없어.
    
     */
    
}