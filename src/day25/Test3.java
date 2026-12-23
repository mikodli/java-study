package day25;

class Test3 {

	/*
	
	각 코드 A~G는 서로 독립적인 코드 조각이야. java.util.*가 import되어 있다고 가정하고, A~F는 main() 내부 코드, G는 별도의 클래스 선언이라고 가정해 줘.
	
	다음 세 가지를 구분해야 해.
	- 컴파일 오류 — 실행 자체가 불가능
	- 컴파일 가능(경고 포함 가능) — 실행은 할 수 있지만 타입 안전성 관련 경고가 있을 수 있음
	- 런타임 예외 — 컴파일에 성공했지만 실행 중 실패
	A
	List<String> codes = new ArrayList<>();
	
	codes.add(100);
	
	
	B
	List<String> codes = new ArrayList<>();
	
	List raw = codes;
	
	raw.add(100);
	
	
	C
	List<String> codes = new ArrayList<>();
	codes.add("R01");
	
	List raw = codes;
	raw.add(100);
	
	String second = codes.get(1);
	
	
	D
	List<String> codes = new ArrayList<>();
	codes.add("R01");
	
	List raw = codes;
	raw.add(100);
	
	Object second = raw.get(1);
	
	System.out.println(second);
	
	
	E
	Object data = new ArrayList<String>();
	
	System.out.println(data instanceof List<?>);
	
	
	F
	Object data = new ArrayList<String>();
	
	System.out.println(data instanceof List<String>);
	
	
	G
	class Printer {
	
	    void print(List<String> values) {
	    }
	
	    void print(List<Integer> values) {
	    }
	}
	
	
	답할 것
	1. A~G 각각 컴파일 가능 여부, 경고 여부, 런타임 결과를 판단해라. (21점, 각 3점)
	A : 컴파일 오류
	B : 컴파일 가능 , 경고 포함
	C : 런타임 오류
	D : 컴파일 가능 , 경고 포함
	E : 컴파일 가능 , 정상 실행
	F : 컴파일 오류
	G : 컴파일 오류
	
	
	2. C에서 예외가 발생하는 정확한 시점과 이유를 설명해라. (2점)
	발생하는 시점 String Second = codes.get(1) 
	codes.get을 String 타입으로 형변환하려고 호출했는데 실제 데이터는 Integer라 예외가 발생
	
	3. F와 G에서 타입 소거가 컴파일 오류에 영향을 주는 이유를 설명해라. (2점)
	F : 런타임에서 타입 인자를 직접 확인할 수 없기 때문
	G : 타입 소거시 양쪽다 print(List)가 되어 버리기 때문
	
	
	이 문제에서 가장 중요한 것은 단순히 "에러 발생"이라고 답하는 것이 아니라 어느 단계에서 어떤 오류가 발생하는지 구분하는 거야.
	
	 */
	
}
