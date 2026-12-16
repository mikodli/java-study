package day22;

import java.util.*;

class ReTest2 {

    static class Storage<T> {

        // A
        private T item;

        // B
        // private static T shared;

        // C
        // private T newItem = new T();

        // D
        // private T[] items = new T[5];

        // E
        private T[] references;

        // F
        private List<T> list = new ArrayList<>();

        // TODO 1:
        // T 타입의 데이터를 item 필드에 저장하고
        // list에도 추가하는 save() 메서드 작성
        public void save(T item){
        	this.item = item;
        	list.add(item);
        }
        
        // TODO 2:
        // item을 반환하는 getItem() 메서드 작성
        
        public T getItem() {
        	return item;
        }
    }

    public static void main(String[] args) {

        // TODO 3:
        // Storage<String> 객체 생성
    	Storage<String> storage = new Storage<>();
    	
        // TODO 4:
        // "Java" 저장 후 출력
    	storage.save("JAVA");
    	
    	System.out.println(storage.getItem());
    	
    }
    
    
    /*

	1. A~F 각각 컴파일 가능 여부를 작성해라.
	A. 가능
	B. 불가
	C. 불가
	D. 불가
	E. 가능
	F. 가능
	
	2. 코드 B의 static T가 불가능한 이유를 설명해라.
	클래스 변수는 클래스가 생성 순간 생성되는것으로 선언시에 타입을 알 수 있는 타입변수를 사용할 수 없다.
	
	3. 코드 C의 new T()와 코드 D의 new T[5]가 불가능한 이유를 각각 설명해라.
	new T()가 구체적으로 어떤 클래스를 생성해야 하는 지 알 수 없기 때문
	new T[5] 지네릭 타입 변수로 배열을 직접 생성하는것은 허용하지 않기 때문
	
	4. 코드 F의 new ArrayList<>()는 왜 가능한가? new T()와 비교해서 설명해라.
	F는 ArrayList라는 클래스를 만들면 되는걸 알기 떄문이고 new T()는 구체적으로 어떤 클래스를 생성해야 하는지 알수 없기 떄문
	
	5. TODO 1~4를 구현하고 출력 결과를 작성해라.
	JAVA
	
	주의: 이번에는 단순히 "지네릭스라서 안 된다"가 아니라 어떤 타입 정보가 없고, 무엇을 실제로 생성하는지 설명하는 것이 핵심.
     */
    
}