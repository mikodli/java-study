package day22;

import java.util.*;

class ReTest1 {

    static class Box<T> {
        private T item;

        void setItem(T item) {
            this.item = item;
        }

        T getItem() {
            return item;
        }
    }

    public static void main(String[] args) {

        Box<Integer> numberBox = new Box<>();

        numberBox.setItem(100);

        System.out.println(numberBox.getItem());

        // 코드 A
        // numberBox.setItem("Kim");

        List<String> names = new ArrayList<>();
        names.add("Lee");

        List raw = names;

        // 코드 B
        raw.add(200);

        System.out.println(raw.get(1));

        // 코드 C
        try {
            String name = names.get(1);
            System.out.println(name);
        } catch (ClassCastException e) {
            System.out.println("TYPE_ERROR");
        }
    }
    
    /*
    
	1. numberBox.setItem(100)이 가능한 이유를 오토박싱이라는 용어를 사용하여 설명해라.
	100은 int 형이지만 numberBox<Integer> numberBox에 지네릭으로 Integer로 선언되어있어 오토박싱으로 int 가 Integer형이 됨
	
	2. 코드 A, B, C를 각각 분석해라. A는 주석을 해제했을 때 컴파일 오류가 발생하는지, B는 실행 가능한지, C는 어떤 예외가 발생하는지 설명해라. 
	A. 컴파일 오류
	B. 실행 가능
	C. ClassCastException오류
	
	3. 코드 A는 컴파일 단계에서 막히는데 코드 C는 실행 중에 문제가 발생하는 이유를 설명해라.
	List raw = names; 
	raw 는 원시타입 Object로 names List<String>으로 했더라도 raw.add(200);에는 컴파일러에서는 Object의 하위인 Integer로 오토캐스팅으로 판단해 컴파일러에선 걸러지지 않는데
	A는 numberBox의 선언을 Box<String> String으로 선언했기 때문에 지네릭자체에서 컴파일 시 String 타입만 가능하도록 확인했기 떄문
    
     */
    
}