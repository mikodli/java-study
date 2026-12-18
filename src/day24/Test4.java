package day24;

import java.util.*;

class Test4 {

    static class Reservation {

        private final String id;

        Reservation(String id) {
            this.id = id;
        }

        String getId() {
            return id;
        }
    }

    static class GroupReservation extends Reservation {

        GroupReservation(String id) {
            super(id);
        }
    }

    // TODO 1:
    // static 지네릭 메서드 copyItems() 작성
    //
    // - 메서드 타입 변수 T 선언
    // - source: List<? extends T>
    // - destination: List<? super T>
    //
    // source의 요소를 destination에
    // 모두 추가할 것
    //
    // addAll() 또는 for문 사용 가능
    
    static <T> void copyItems(List<? extends T> source,
    		List<? super T> destination) {
    		destination.addAll(source);
    }
    

    public static void main(String[] args) {

        List<GroupReservation> groups =
            new ArrayList<>();

        groups.add(new GroupReservation("G01"));
        groups.add(new GroupReservation("G02"));

        List<Reservation> reservations =
            new ArrayList<>();

        reservations.add(new Reservation("R01"));

        List<String> statuses =
            Arrays.asList("OPEN", "CLOSED");

        List<Object> audit =
            new ArrayList<>();

        // TODO 2:
        // copyItems()를 이용하여
        // groups → reservations 복사
        copyItems(groups, reservations);
        
        // TODO 3:
        // 같은 copyItems()를 이용하여
        // statuses → audit 복사
        copyItems(statuses , audit);

        // TODO 4:
        // reservations의 모든 예약 ID를
        // for문으로 한 줄씩 출력
        for(Reservation r : reservations) {
        	System.out.println(r.getId());
        }
        
        // TODO 5:
        // audit 리스트 전체 출력
        System.out.println(audit.toString());
        
        // TODO 6:
        // reservations.size() 출력
        System.out.println(reservations.size());
        
        // TODO 7:
        // audit.size() 출력
        System.out.println(audit.size());
        
    }
    
    /*
    
    Part A — 직접 구현 (22점)
	1. TODO 1에서 지네릭 메서드 copyItems()를 작성해라. (8점)
	
	2. TODO 2~7을 완성해라. (9점)
	
	3. 전체 출력 결과를 순서대로 작성해라. (5점)
	R01
	G01
	G02
	[OPEN, CLOSED]
	3
	2
	
	Part B — 설계와 타입 검증 (8점)
	다음 코드는 앞의 Test4와 별개로 컴파일 가능 여부만 분석하는 코드야.
	A
	List<GroupReservation> groups = new ArrayList<>();
	
	List<Reservation> reservations = groups;
	
	
	B
	List<GroupReservation> groups = new ArrayList<>();
	
	copyItems(groups, new ArrayList<Object>());
	
	
	C
	List<GroupReservation> groups = new ArrayList<>();
	
	copyItems(groups, new ArrayList<String>());
	
	
	D
	List<String> statuses = Arrays.asList("OPEN");
	
	List<Object> audit = new ArrayList<>();
	
	copyItems(statuses, audit);
	
	
	답할 내용:
	- A~D 각각 컴파일 가능 여부와 이유를 설명해라. (5점)
	A : 불가능 왜냐하면 Reservation 과 GroupReservation이 상속관계에 있다해서 List<Reservation> 과 List<GroupReservation>이 상속관계에 있지 않기 때문
	B : 가능 왜냫면 Object는 모든 객체들의 부모격으로 모든 클래스가 상속하고있기 때문에 어디서든 가능
	C : 불가능 매개변수가 Reservation과 String은 서로 관계가 없는 클래스라 super의 add에 포함할 수 없다.
	D : 가능 위코드에서 이미 실행했고 B와 동일한 이유 String 도 결국 Object의 하위이기 때문
	
	- copyItems()에서 <T>를 선언하는 이유는 무엇인가? 단순히 매개변수를 List<?> source, List<?> destination으로 선언했을 때의 문제와 비교해 설명해라. (3점)
    <T> 선언하는 이유는 들어오는 매개변수를 타입변수로 선언하기 위함 
    List<?> source, List<?> destination은 서로 다른 타입이 들어올 수 있고 그 타입들이 서로 상속관계나 특별한 관계가 아닐 가능성이 있어서 사용 불가능
    
    
    */
    
}