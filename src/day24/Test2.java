package day24;

import java.util.*;

class Test2 {

    // TODO 1:
    // static 지네릭 메서드 first() 작성
    //
    // List<T>를 매개변수로 받음
    // 첫 번째 요소를 T로 반환
    //
    // 리스트에는 요소가 반드시 1개 이상
    // 존재한다고 가정한다.
	static <T> T first(List<T> list) {
		return list.get(0);
	}
	
	
    // TODO 2:
    // static 지네릭 메서드 createList() 작성
    //
    // 매개변수 없음
    // 비어 있는 ArrayList<T>를 생성하여 반환
    //
    // 반환한 리스트는 수정 가능해야 한다.
	static <T> List<T> createList(){
		return new ArrayList<T>();
	}
	
	
    public static void main(String[] args) {

        List<String> names =
            Arrays.asList("Kim", "Lee");

        List<Integer> numbers =
            Arrays.asList(7, 9);

        // TODO 3:
        // first(names)의 결과를
        // String 변수에 저장 후 출력
        String str1 = first(names);
        System.out.println(str1);
        // TODO 4:
        // first(numbers)의 결과를
        // Integer 변수에 저장 후 출력
        Integer int1 = first(numbers);
        System.out.println(int1);
        // TODO 5:
        // createList()를 사용하여
        // List<String> codes 생성
        List<String> codes = createList();
        
        // TODO 6:
        // codes에 "R01", "R02" 추가 후
        // 리스트 전체 출력
        codes.add("R01");
        codes.add("R02");
        
        System.out.println(codes.toString());
        
    }
    
    /*
    
    Part A — 구현 (15점)
	TODO 1~6을 완성하고 출력 결과 3줄을 작성해라.
	Kim
	7
	[R01, R02]
	
	Part B — 코드 분석 (10점)
	다음 네 코드는 모두 서로 독립적인 코드 조각이야. 위에서 구현한 first()와 createList()가 존재한다고 가정하고 컴파일 가능 여부를 판단해 줘.	
	A
	List<Integer> numbers = Arrays.asList(10, 20);
	
	String value = first(numbers);
	컴파일 불가능
	
	B
	List<Integer> numbers = createList();
	
	numbers.add(100);
	가능
	
	C
	List<String> names = Test2.<Integer>createList();
	불가능
	
	D
	List<String> names = Arrays.asList("Kim", "Lee");
	
	Object value = first(names);
	가능
	
	답할 내용:
	- A~D 각각 컴파일 가능 여부와 이유를 설명해라. (8점)
	A numbers의 List의 타입은 Integer로 선언되어있어
	String value에는 타입추론에 의해 value값이 아닌 Integer가 들어와 컴파일 에러가 발생
	
	B : numbers를 List<Integer>로 선언 후 add int형인 100을 햇을떄 오토박싱으로 Integer형으로 변환 후 처리하기때문에 가능
	
	C : names는 <String>으로 선언했는데 createList()의 형태를 <Integer> 형태로 했기때문에 타입이 달라 컴파일 오류
	
	D : first(names)의 리턴값은 위에서 선언한 String 값으로 Object value에 선언이 가능함
	
	- createList()에는 매개변수가 없는데도 List<String> codes = createList();에서 String을 추론할 수 있는 이유를 설명해라. (2점)
	리턴값에 List<T> 로 선언했기에 앞에 List<String>으로 codes 의 타입을 선언함과 동시에 타입추론으로 T에 String이 들어감
	
	핵심 평가: 타입 추론은 메서드 매개변수뿐 아니라 결과를 사용하는 문맥도 활용할 수 있다는 사실을 이해하는가?
    
     */
}