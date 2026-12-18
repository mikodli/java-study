package day24;

class Test1 {

    static class Box<T> {

        private final T value;

        Box(T value) {
            this.value = value;
        }

        T getValue() {
            return value;
        }

        // TODO 1:
        // static 지네릭 메서드 echo() 작성
        //
        // - 메서드 타입 변수 U 사용
        // - U 타입의 value를 매개변수로 받음
        // - 전달받은 값을 그대로 반환
        
        static <U> U echo(U value) {
        	return value;
        }
        
    }

    public static void main(String[] args) {

        // TODO 2:
        // Box<String> 객체 생성
        // 값: "R01"
    	Box<String> str = new Box<>("R01");

        // TODO 3:
        // Box<Integer> 객체 생성
        // 값: 3
    	Box<Integer> intg = new Box<>(3);

        // TODO 4:
        // 두 Box의 값을 각각 출력
    	System.out.println(str.getValue());
    	System.out.println(intg.getValue());

        // TODO 5:
        // Box.echo()를 호출하여
        // "OK"와 100을 각각 출력
    	System.out.println(Box.echo("OK"));
    	System.out.println(Box.echo(100));
    	
    }
    
    /*
    
	1. TODO 1~5를 구현하고 전체 출력 결과 4줄을 작성해라. (14점)
	R01
	3
	OK
	100

	2. Box<T>의 T와 static <U> U echo(U value)의 U는 어떤 차이가 있는가? (3점)
	Box<T>는 클래스 객체의 타입을 나타내는것
	static <U>는 echo() 메서드의 타입을 타입변수로 반환타입 및 매개변수의 타입을 사용하겠다는 것 클래스 타입의 T와는 독립적
	
	3. 아래 선언은 왜 컴파일할 수 없는가? (3점)
	
	class InvalidBox<T> {
	
	    static T shared; // 컴파일 가능 여부 분석
	
	}
	클래스의 타입변수 T는 
	그대로 static 변수 또는 메서드에 사용 불가능 
	사용하려면 독립적으로 선언해야함
	
	핵심 평가: 지네릭 클래스에 속한 타입 변수와 지네릭 메서드가 독립적으로 선언한 타입 변수를 구분하는가?
    
     */
    
}