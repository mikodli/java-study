package day20;

import java.util.*;

class LastTest2 {

    public static void main(String[] args) {

        List<StringBuilder> source =
            new ArrayList<>();

        source.add(new StringBuilder("A"));
        source.add(new StringBuilder("B"));

        List<StringBuilder> dest =
            new ArrayList<>(
                Arrays.asList(
                    new StringBuilder(""),
                    new StringBuilder("")
                )
            );

        Collections.copy(dest, source);

        // TODO 1:
        // 현재 source의 내용을 독립적으로 보관할
        // List<String> snapshot을 생성하라.
        //
        // 조건:
        // - source의 StringBuilder 내용을 String으로 변환
        // - 원본 리스트와 독립된 새로운 리스트 생성
        // - snapshot은 수정 불가
        // - 이후 source의 내용 변경에도 영향받지 않아야 함
        
        List<String> copy = new ArrayList<>();
        for(StringBuilder sb : source) {
        	copy.add(sb.toString());
        }
        List<String> snapshot = new ArrayList<>(
        		Collections.unmodifiableList(new ArrayList<>(copy))
        );
        
        source.get(0).append("X");

        dest.set(1, new StringBuilder("C"));

        System.out.println(source.get(0));
        System.out.println(dest.get(0));
        System.out.println(source.get(1));
        System.out.println(dest.get(1));

        // TODO 2:
        // snapshot 출력
        System.out.println(snapshot);
        
        /*
        
		1. TODO 1, 2를 구현해라.
		
		2. 출력 5줄을 작성해라.
		AX
		AX
		B
		C
		[A, B]
		
		3. Collections.copy(dest, source) 이후 source.get(0).append("X")가 dest에도 영향을 주는 이유는?
		얀은 복사로 dest참조변수의 참조값은 source의 참조값과 다른 ArrayList 를 참조하지만 
		그 내부 객체의 참조값은 동일한데 0번째 인덱스에 있는 내부객체가 가변객체라 append X를 해도 객체내용이 변하지 객체 자체가 달라지지 않기 때문
		
		4. dest.set(1, new StringBuilder("C"))는 왜 source에 영향을 주지 않는가?
		dest가 참조하고있는 ArrayList랑 
		source가 참조하고있는 ArrayList랑 서로 다른 객체이기 때문
		
		5. Collections.copy()는 깊은 복사인가, 얕은 복사인가?
		얕은 복사
		
		6. Collections.unmodifiableList(new ArrayList<>(source))만으로는 이번 문제의 독립 스냅샷 조건을 만족하지 못하는 이유는?
		- 외부에 제공하는 읽기 전용 목록은 제공한 시점의 내용을 유지해야 하지 못하기 때문
		원본과 독립적으로 되어있지 않기 때문
		원본이 나중에 수정되면 스냅샷도변경되어 보이기 떄문
		
		
		
         */
        
        List<String> original = new ArrayList<>();

        List<String> checked =
            Collections.checkedList(original, String.class);

        List rawChecked = checked;

        try {
            rawChecked.add(100);
        } catch (ClassCastException e) {
            System.out.println("TYPE_ERROR");
        }

        List rawOriginal = original;
        rawOriginal.add(200);

        System.out.println(original.size());
        System.out.println(original.contains(200));
        
        /*

		7. 출력 3줄을 작성해라.
		TYPE_ERROR
		1
		true
		
		8. rawChecked.add(100)은 실패하지만 rawOriginal.add(200)은 가능한 이유는?
		Java의 제네릭은 대부분의 타입정보가 컴파일 과정에서 소거되는 타입 소거(Type Erasure)방식이라 
		컴파일 시점의 제네릭 타입 검사를 우회할 수 있음
		
		하지만 checkedList는 실제 요소 추가 시점에 타입 검사를 수행하기 때문에 불가능
		
		9. List<String>으로 선언했는데도 Integer가 들어갈 수 있는 이유를 제네릭 타입 소거와 raw 타입 관점에서 설명해라.
		Java의 제네릭은 대부분의 타입정보가 컴파일 과정에서 소거되는 타입 소거(Type Erasure)방식이라 
		컴파일 시점의 제네릭 타입 검사를 우회할 수 있음
        
        
         */
        
    }
}