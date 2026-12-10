package day22;

class Test1 {

    static class Box<T> {

        // TODO 1:
        // T 타입의 private 필드 item 선언
    	private T item;
    	
        // TODO 2:
        // T 타입의 값을 전달받아 저장하는
        // setItem() 메서드 구현
    	void setItem(T item){
    		this.item = item;
    	}
    	
        // TODO 3:
        // 저장된 값을 반환하는
        // getItem() 메서드 구현
    	
    	T getItem() {
    		return item;
    	}
    	
    }

    public static void main(String[] args) {

        // TODO 4:
        // Box<String> 객체 nameBox 생성
    	Box<String> nameBox = new Box<>();

        // TODO 5:
        // nameBox에 "Kim" 저장
    	nameBox.setItem("Kim");
        
    	// TODO 6:
        // nameBox의 값을 String으로 받아 출력
    	System.out.println(nameBox.getItem());
        
    	// TODO 7:
        // Box<Integer> 객체 peopleBox 생성
    	Box<Integer> peopleBox = new Box<>();
        
    	// TODO 8:
        // peopleBox에 3 저장 후 출력
    	peopleBox.setItem(3);
    	System.out.println(peopleBox.getItem());
    }
    
    
    /*
    

	1. TODO 1~8을 직접 구현해라.
	
	2. 출력되는 2줄을 작성해라.
	Kim
	3
	
	3. class Box<T>에서 T는 무엇을 의미하는가?
	타입매개변수
	
	4. Box<String>에서 setItem(100)을 호출하면 어떤 문제가 발생하는가?
	java.lang.ClassCastException 에러 발생
	
	5. getItem()의 반환 타입을 Object가 아닌 T로 선언했을 때 어떤 장점이 있는가?
	자동 형변환으로 코드의 양이 줄어든다.
	
	6. Box<String>과 Box<Integer>를 사용하기 위해 Box 클래스 자체를 두 개 작성해야 하는가? 이유는?
	Box<T>의 지네릭 클래스 하나만 작성하면 된다. 데이터 타입을 매개변수처럼 지정할 수 있도록 하는 기능이라.
	
	7. Box<Integer>에 3이라는 int 값을 저장할 수 있는 이유를 설명해라.
    지네릭이 자동으로 형변환을 해주기 때문
    
     */
    
}