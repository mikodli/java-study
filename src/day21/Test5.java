package day21;

import java.util.*;

class Test5 {

    public static void main(String[] args) {

    	/*
		- 외부에서는 메모 목록을 수정할 수 없어야 한다.
		- 목록을 제공한 이후 원본이 바뀌어도 기존 메모 내용이 유지되어야 한다.
		- 원본 요소는 StringBuilder라는 가변 객체다.
    	 */
    	
        List<StringBuilder> original =
            new ArrayList<>();

        original.add(new StringBuilder("예약확인"));
        original.add(new StringBuilder("입금대기"));

        List<StringBuilder> view =
            Collections.unmodifiableList(original);

        // TODO 1:
        // List<String> snapshot 생성
        //
        // 조건:
        // - StringBuilder 내용을 String으로 변환
        // - 독립된 리스트 생성
        // - 수정 불가
        // - original 이후 변경에 영향받지 않음
        List<String> copied = new ArrayList<>();
        for(StringBuilder sb : original) {
        	copied.add(sb.toString());
        }
        
        List<String> snapshot = Collections.unmodifiableList(new ArrayList<>(copied));        
        
        original.get(0).append("-완료");

        original.set(
            1,
            new StringBuilder("입금완료")
        );

        System.out.println(view);

        // TODO 2:
        // snapshot 출력
        System.out.println(snapshot);
        
        
        try {
            view.add(new StringBuilder("추가"));
        } catch (UnsupportedOperationException e) {
            System.out.println("VIEW_ERROR");
        }

        // TODO 3:
        // snapshot에 "추가"를 넣으려고 시도
        // 수정 불가 예외가 발생하면
        // SNAPSHOT_ERROR 출력
        try {
        	snapshot.add(new String("추가"));
        } catch (UnsupportedOperationException e) {
            System.out.println("SNAPSHOT_ERROR");
        }
        
        /*
        
		1. TODO 1~3을 구현해라.
		
		2. 출력되는 전체 4줄을 작성해라.
		[예약확인-완료, 입금완료]
		[예약확인, 입금대기]
		VIEW_ERROR
		SNAPSHOT_ERROR
		
		3. view와 snapshot의 구조적인 차이를 설명해라.
		view 는 original을 그대로 view 로 만든것으로 original이 변경되면 view가 보여주는 내용도 동일하게 변경됨
		snapshot은 StringBuilder의 가변객체를 String 불변객체로 변경하며 original의 List객체를 그대로 참조하는것이 아닌 new ArrayList로 새로윤 객체를 만들고 original의 내용을 복사한 copied의 내용을 복사해서
		original 이 변경되어도 snapshot의 내용은 변경되지 않는다.
		
		
		4. new ArrayList<>(original)만 사용하면 왜 완전한 독립 스냅샷이 되지 않는가?
		original이 참조하고있는 StringBuilder는 가변객체로 변경된 내용이 반영되기 때문
		
		5. Collections.copy()로 원본 객체를 복사하면 내부 StringBuilder까지 깊게 복사되는가?
		얕은 복사가 됨
		
		6. 다음 코드가 수정 불가 스냅샷을 만들지 못하는 이유는?
		List<String> snapshot = new ArrayList<>(
		    Collections.unmodifiableList(copy)
		);
		copy의 객체를 바라보는 view로 만들었기 때문 새로운 객체를 생성 후 copy의 내용을 복사해야 수정이 불가가 완료됨
		* new ArrayList<>() 때문에 수정 가능한 리스트를 반환함.
		
		7. unmodifiableList()가 보장하는 것과 보장하지 않는 것을 각각 설명해라.
        보장하는것은 뷰 자체로 변경은 불가능함.
        원본 변경은 보장하지 않음
         */
    }
}