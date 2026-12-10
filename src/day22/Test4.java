package day22;

import java.util.*;

class Test4 {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Kim");
        names.add("Lee");

        // TODO 1:
        // names를 List<Object> 변수에
        // 직접 대입하는 코드를 작성한 뒤,
        // 컴파일 가능 여부를 확인해라.
        //
        // 컴파일 오류가 발생하는 코드는
        // 주석 처리하여 나머지를 실행할 것.
        //List<Object> objects = names; //컴파일 불가능
        
        
        // TODO 2:
        // List<Object> objects 생성
        List<Object> objects = new ArrayList<>();
        
        // TODO 3:
        // objects에 "Park" 추가
        objects.add("Park");
        
        // TODO 4:
        // objects에 Integer 100 추가
        objects.add(100);
        
        System.out.println(objects);

        Object obj = "Kim";

        System.out.println(obj);
    }
    
    /*

	1. TODO 1~4를 작성해라.
	
	2. 정상 실행되는 코드의 출력 2줄은?
	[Park, 100]
	Kim
	
	3. Object obj = "Kim";은 가능한데 List<Object> objects = names;는 불가능한 이유는?
	String 은 Object 의 하위타입이라 Object obj = "Kim";이 가능한데 
	List<Object> 는 Integer를 저장할 수 있지만 실제 참조하는 리스트는 List<String> 이므로 타입 안정성이 깨짐
	String Object의 하위 타입이라해서 List<String>이 List<Object> 의 하위타입이 되는것이 아님 타입인자가 다르기때문
	
	4. 다음 두 선언의 차이를 설명해라.
	List<Object> list1 = new ArrayList<Object>();
	
	List<String> list2 = new ArrayList<String>();
	list1은 List의 타입인자를 Object로 선언
	list2는 List의 타입인자를 String으로 선언
	
	5. 다음 코드는 컴파일 가능한가?
	Collection<String> collection =
	    new ArrayList<String>();
	가능
	
	6. 다음 코드는 컴파일 가능한가?
	List<Object> objects =
	    new ArrayList<String>();
	불가능
	
	7. 지네릭스의 **무공변성(Invariance)**이란 무엇인지 이번 예제를 활용해 설명해라.
	List<Object> objects = names; objects와 names의 타입인자가 달라 대입 불가능한 성질
	
     */
    
}