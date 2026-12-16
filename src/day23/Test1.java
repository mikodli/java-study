package day23;

class Test1 {

    static class NumberBox<T extends Number> {

        private T value;

        // TODO 1:
        // T 타입의 값을 받는 생성자 구현
        NumberBox(T value){
        	this.value = value;
        }

        // TODO 2:
        // 저장된 숫자를 double 타입으로
        // 반환하는 getDoubleValue() 구현
        double getDoubleValue() {
        	return value.doubleValue();
        }

        // TODO 3:
        // 저장된 숫자가 threshold 이상이면
        // true를 반환하는 isAtLeast(double threshold)
        // 메서드 구현
        boolean isAtLeast(double threshold) {
        	if(value.doubleValue() >= threshold) {
        		return true;
        	}else {
        		return false;
        	}
        }
        
    }

    public static void main(String[] args) {

        // TODO 4:
        // NumberBox<Integer>에 100 저장
    	NumberBox<Integer> integerBox = new NumberBox<Integer>(10);
    	
        // TODO 5:
        // NumberBox<Double>에 85.5 저장
    	NumberBox<Double> doubleBox = new NumberBox<Double>(85.5);
    	
        // TODO 6:
        // 두 객체의 getDoubleValue() 출력
    	System.out.println(integerBox.getDoubleValue());
    	System.out.println(doubleBox.getDoubleValue());
    	
        // TODO 7:
        // Integer 객체의 isAtLeast(90) 출력
    	System.out.println(integerBox.isAtLeast(90));
    	
        // TODO 8:
        // Double 객체의 isAtLeast(90) 출력
    	System.out.println(doubleBox.isAtLeast(90));
    	
        // 아래 코드는 컴파일 가능 여부만 판단
        // NumberBox<String> invalid =
        //     new NumberBox<>("100");
    }
    
    /*
	
	1. TODO 1~8을 구현하고 출력되는 4줄을 작성해라. (12점)
	10.0
	85.5
	false
	false
	
	2. NumberBox<String>이 컴파일되지 않는 이유는? (2점)
	왜냐하면 타입변수 T extends Number Number를 상속받아서 쓰기 때문에 Number 를 포함한 Number를 상속하고있는 타입만 컴파일이 가능
	
	3. <T extends Number>를 선언하면 value.doubleValue()를 사용할 수 있는 이유는? (3점)
	private T value;의 타입이 Number를 포함한 Number를 상속한 숫자들의 값만들어올 수 있기 때문에 doubleValue()형태가 사용 가능하게됨
	
	4. <T>로만 선언하면 같은 메서드 호출이 불가능한 이유는? (3점)
    T로만 선언시 T의 타입이 String 타입 Object타입 , Boolean 타입등 다양한 타입이 들어올 수 있기 때문에 딱 doubleValue이런식으로 사용은 불가능하다.
    
     */
    
}