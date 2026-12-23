package day25;

import java.util.*;

class Test4 {

    // TODO 1:
    // static 지네릭 메서드 checkedCopy() 작성
    //
    // 매개변수:
    // List<?> source
    // Class<T> type
    //
    // 반환 타입:
    // List<T>
    //
    // 구현 요구사항:
    // 1. 비어 있는 ArrayList<T> 생성
    // 2. source의 요소를 Object로 순회
    // 3. type.cast(item)으로 타입 검사 및 변환
    // 4. 검증한 요소를 새 리스트에 추가
    // 5. 새 리스트 반환
	static <T> List<T> checkedCopy(List<?> source,
			Class<T> type){
		
		List<T> result = new ArrayList<T>();
		
		for(Object value : source) {
			result.add(type.cast(value));
		}
		
		return result;
	}
	
	
    public static void main(String[] args) {

        List<?> valid = Arrays.<Object>asList(
            "R01", "R02"
        );

        List<?> mixed = Arrays.<Object>asList(
            "R01", 100, "R03"
        );

        // TODO 2:
        // valid를 String.class로 검증하여
        // List<String> safe 생성 후 출력
        List<String> safe = checkedCopy(valid, String.class);
        
        System.out.println(safe.toString());
        
        try {

            // TODO 3:
            // mixed를 String.class로 검증하여
            // List<String> failed 생성 후 출력
            //
            // 타입 오류 발생 시 아래 catch로 이동
        	List<String> failed = checkedCopy(mixed, String.class);
        	

        } catch (ClassCastException e) {
            System.out.println("TYPE_ERROR");
        }

        // TODO 4:
        // 원본 mixed 리스트 전체 출력
        System.out.println(mixed.toString());
        // TODO 5:
        // [10, 20]으로 이루어진
        // List<?> 정수 리스트 생성
        //
        // checkedCopy()와 Integer.class를 사용해
        // List<Integer>로 검증 복사
        //
        // 0번과 1번 요소의 합계 출력
        List<?> last = Arrays.<Object>asList(
                10 , 20
            );
        
        List<Integer> lastCopy = checkedCopy(last, Integer.class);
        System.out.println(lastCopy);
    }
    
    /*
    
    Part A — 직접 구현 (23점)
	1. TODO 1의 checkedCopy()를 작성해라. (12점)
	
	2. TODO 2~5를 구현해라. (7점)
	
	3. 전체 출력 결과 4줄을 작성해라. (4점)
	[R01, R02]
	TYPE_ERROR
	[R01, 100, R03]
	[10, 20]

	Part B — 실무 설계 설명 (7점)
	1. 다음 코드가 위험한 이유를 설명해라. (2점)
	Object data = Arrays.asList("R01", 100);
	
	@SuppressWarnings("unchecked")
	List<String> codes = (List<String>) data;
	data에 String값만 들어있는것이 아니고, 아닐 수 있기 때문에 SuppressWarnings로 처리를 한다 해도 강제 형변환해서 넣는것은 문제가 발생할 수 있음
	
	2. checkedCopy()의 type.cast(item)은 무엇을 검증하는가? (2점)
	itme를 type 의 형태로 형변환을 함
	
	3. checkedCopy()가 새로운 ArrayList<T>를 생성하는 이유와 원본 source에 미치는 영향을 설명해라. (2점)
	원본 source에는 영향을 끼치지 않고 새로운 객체에 형변환을 해서 넣어서 리턴해주기 위함
	
	4. String.class를 전달하면 List<String>의 요소 타입까지 검사할 수 있는데, 그렇다고 List<String>과 같은 중첩된 지네릭 타입 인자 전체를 Class<T> 하나로 검증할 수 있는 것은 아닌 이유를 설명해라. (1점)
	몰루
	
	중요: 이 문제의 정상 구현에서는 mixed의 두 번째 요소인 Integer를 검증하는 순간 예외가 발생해야 해. 잘못된 요소를 조용히 건너뛰거나 문자열로 변환해서 저장하면 요구사항을 충족하지 못해.
    
     */
    
}