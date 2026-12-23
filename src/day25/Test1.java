package day25;

import java.util.*;

class Test1 {

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {

        List<String> codes = new ArrayList<>();
        codes.add("R01");

        // TODO 1:
        // codes와 동일한 리스트를 참조하는
        // Raw Type 변수 raw 선언
        List raw = codes;

        // TODO 2:
        // raw를 통해 정수 100 추가

        raw.add(100);
        
        System.out.println(codes.size());

        // TODO 3:
        // raw.get(1)을 Object 변수 second로 받기
        // second의 실제 클래스 단순 이름 출력
        // 힌트: getClass().getSimpleName()
        Object second = raw.get(1);
        System.out.println(second.getClass().getSimpleName());        
        
        try {

            // TODO 4:
            // codes.get(1)을 String 변수에 저장
            // 저장한 값을 출력
        	String str = codes.get(1);

        } catch (ClassCastException e) {
            System.out.println("TYPE_ERROR");
        }

        // TODO 5:
        // raw에 "R02" 추가 후
        // codes.get(2)를 출력
        raw.add("R02");
        System.out.println(codes.get(2));
    }
    
    /*
    답할 것
	1. TODO 1~5를 완성해라. (12점)
	
	2. 전체 출력 결과 4줄을 작성해라. (5점)
	2
	Integer
	TYPE_ERROR
	R02
	
	3. codes와 raw가 서로 다른 리스트 객체를 생성하는지 설명해라. (2점)
	codes가 참조하고 있는 리스트 객체를 raw도 참조함
	
	4. raw.add(100)은 가능한데 codes.add(100)은 불가능한 이유는 무엇인가? (3점)
	raw의 선언을 List Raw Type 변수로 선언했기 때문에 무검사로 raw.add(100)이 가능하지만 codes는 List<String>선언했기 때문에 int 형인 100 불가
	
	5. raw.get(1)을 Object로 받는 것은 가능한데 codes.get(1)을 String으로 받을 때 예외가 발생하는 이유는? (3점)
	raw.get(1)은 어떤값이 리턴되어도 Object는 다 받을 수 있는데 codes.get(1)은 List<String>이지만 1인덱스의 값의 타입은 Integer형이므로 String으로 형변환을 하려했지만 Integer이므로 형변환이 불가해 예외가 발생
	
	주의: @SuppressWarnings는 이번 실행 예제에서 경고를 억제하기 위한 것이야. 이 애너테이션을 제거하면 Raw Type 관련 컴파일 경고가 발생할 수 있지만, 잘못된 타입을 자동으로 차단하지는 않아.
     */
    
}