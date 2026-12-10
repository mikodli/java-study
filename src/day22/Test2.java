package day22;

class Test2 {

    static class Pair<K, V> {

        // TODO 1:
        // K 타입의 private 필드 key 선언
    	private K key;

        // TODO 2:
        // V 타입의 private 필드 value 선언
    	private V value;
    	
        // TODO 3:
        // K key, V value를 전달받는 생성자 구현
    	Pair(K key, V value) {
    		this.key = key;
    		this.value = value;
    	}
    	
        // TODO 4:
        // K를 반환하는 getKey() 구현
    	K getKey() {
    		return key;
    	}
        // TODO 5:
        // V를 반환하는 getValue() 구현
    	V getValue() {
    		return value;
    	}
    	
    }
    

    public static void main(String[] args) {

        // TODO 6:
        // 예약 ID "R01"과 예약 인원 3을
        // Pair<String, Integer>에 저장
    	Pair<String, Integer> pair = new Pair<>("R01", 3);    	
    	
        // TODO 7:
        // 예약 ID 출력
    	System.out.println(pair.getKey());    	
    	
        // TODO 8:
        // 예약 인원 출력
    	System.out.println(pair.getValue());
    	
        // TODO 9:
        // Pair<Integer, String> 타입의 객체 생성
        // Key = 100, Value = "Kim"
    	Pair<Integer, String> pair2 = new Pair<>(100, "Kim");    	
    	
        // TODO 10:
        // 위 객체의 Key와 Value를 각각 출력
    	System.out.println(pair2.getKey());    	
    	System.out.println(pair2.getValue());

    }
    
    /*

	1. TODO 1~10을 구현해라.
	
	2. 출력되는 전체 4줄을 작성해라.
	R01
	3
	100
	Kim

	3. Pair<K, V>에서 K와 V는 반드시 같은 타입이어야 하는가?
	상관없다.
	
	4. Pair<String, Integer>에 값을 저장하면 getKey()와 getValue()의 반환 타입은 각각 무엇인가?
	getKey() 는 String 
	getValue()는 Integer 
	
	5. 다음 코드가 컴파일되는지 판단하고 이유를 설명해라.
	Pair<String, Integer> pair =
	    new Pair<>("R01", 3);
	
	Integer people = pair.getValue();
	컴파일 됨 pair객체의 getValue()는 지네릭이 Integer로 선언했기 때문에.
	
	
	6. 다음 코드는 정상적으로 컴파일되는가?
	Pair<String, Integer> pair =
	    new Pair<Integer, String>(100, "Kim");
	인자의 타입이 다르기때문에 컴파일이 되지 않음
	
	7. new Pair<>()에서 <>의 역할을 설명해라.
	다이아몬드 연산자로 타입 인자를 추론함
    
     */
    
}