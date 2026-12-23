package day25;

import java.util.*;

class ReTest1 {

    public static void main(String[] args) {
        List<?> data = Arrays.<Object>asList(
            "R01", 100, "R03"
        );

        System.out.println(
            data instanceof List<?>
        );

        System.out.println(
            List.class.cast(data).size()
        );

        try {
            for (Object item : data) {
                String value = String.class.cast(item);
                System.out.println(value);
            }
        } catch (ClassCastException e) {
            System.out.println("TYPE_ERROR");
        }
    }
    
    /*
    문제 1 — 출력 결과 (3점)
	true
	3
	R01
	TYPE_ERROR

	
	문제 2 — 타입 검사 차이 (3점)
	다음 두 코드의 차이를 설명해 줘.
	List.class.cast(data);
	data가 List타입인지 확인.
	
	String.class.cast(item);
	item이 String타입인지 확인.
	item 이 String 형태로 형변환이 불가능한 것들은 예외가 발생할 수 있음
	
	특히 List.class.cast(data)는 성공하는데, String.class.cast(item)은 특정 요소에서 실패할 수 있는 이유를 설명해야 해.
	
	문제 3 — 타입 소거 (2점)
	다음 코드가 컴파일되지 않는 이유를 설명해 줘.
	// List<String>.class
	List< > 의 String 타입인자는 직접 확인할 수 없기 때문
	
	문제 4 — null 처리 (2점)
	다음 코드의 실행 결과와 이유를 작성해 줘.
	String value = String.class.cast(null);
	
	System.out.println(value);
	
	null을 전달하면 예외 없이 null을 반환하기 때문에 cast()가 null 여부까지 검증하는 것은 아님
     */
    
}