package day22;

import java.util.*;

class Test3 {

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Kim");
        names.add("Lee");

        List raw = names;

        raw.add(100);

        System.out.println(names.size());

        System.out.println(names.get(0));

        try {

            String name = names.get(2);

            System.out.println(name);

        } catch (ClassCastException e) {

            System.out.println("TYPE_ERROR");
        }

        System.out.println(raw.get(2));
    }
    
    /*

		1. 출력되는 전체 4줄을 작성해라.
		3
		Kim
		TYPE_ERROR
		100
		
		2. List<String>인데 raw.add(100)이 실행될 수 있는 이유는?
		raw객체에는 List의 타입을 선언하지 않았기 때문에.
		
		3. List raw = names;는 새로운 ArrayList 객체를 생성하는가?
		참조변수 names의 참조값을 raw도 동일하게 참조함.
		
		4. String name = names.get(2)에서 어떤 오류가 발생하는가?
		names.get(2)는 int 타입의 100이므로 ClassCastException 발생
		
		5. raw.get(2)와 names.get(2)는 같은 리스트의 요소를 조회하는데, 왜 사용하는 문맥에 따라 예외 발생 여부가 달라지는가?
		names는 List<String>으로 선언했기 때문에 .get(2)의 값 100을 출력하지 못하고
		raw는 List의 타입을 정하지 않았기때문에 int 값을 넣을 수 있다.
		
		6. Raw Type은 무엇이며, 지네릭스를 사용하는 코드와 비교했을 때 어떤 위험이 있는가?
		타입인자를 생략해 사용한 원시타입이며 이와같이 타입안정성을 낮춤
		
		7. names에 String만 저장되도록 컴파일 시점의 타입 안정성을 유지하는 방법을 설명해라.
    	 List raw = names; -> List<String> raw = names;
    
     */
    
}