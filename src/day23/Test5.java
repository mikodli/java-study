package day23;

import java.util.*;

class Test5 {

    static class Reservation {

        String id;

        Reservation(String id) {
            this.id = id;
        }
    }

    static class GroupReservation extends Reservation {

        GroupReservation(String id) {
            super(id);
        }
    }

    public static void main(String[] args) {

        List<GroupReservation> groups = new ArrayList<>();

        groups.add(new GroupReservation("G01"));

        List<? super GroupReservation> source = groups;

        // 오류 후보 A
        source.add(new GroupReservation("G02"));

        List<? super GroupReservation> destination =
            new ArrayList<GroupReservation>();

        
        // 오류 후보 B
        //Reservation reservation = destination.get(0);

        // 오류 후보 C
        //List<Reservation> converted = groups;

        // 오류 후보 D
        //destination.add(source.get(0));
                
        
        // 오류 후보 E
        //Object obj = destination.get(0);
    }
    
    /*
    
    요구사항은 다음과 같아.
	- 단체 예약 목록에서 예약 데이터를 조회할 수 있어야 한다.
	- 일반 예약 목록으로 데이터를 복사할 수 있어야 한다.
	- 컴파일 오류 없이 타입 안정성을 유지해야 한다.
    
    답할 것
	1. 오류 후보 A~E 각각 컴파일 가능 여부를 판단해라. (5점)
	A : 불가능
	B : 불가능
	C : 불가능
	D : 가능
	E : 가능
	
	2. 컴파일 오류가 발생하는 코드의 원인을 정확히 설명해라. (5점)
	A : source의 타입은 List<? extends Reservation> 으로 선언되어 정확한 List 의 타입이 나와있지 않아 그 하위인 GroupReservation 으로 add할 때 타입오류가 발생함
	B : destination 의 타입은 List<? super Reservation> 으로 Reservation 을 포함한 그보다 상위 클래스만으로 제한하는데 
	Reservation reservation 에는 넣을 수 가 없음 Reservation 을 포함한 상위라 Object도 들어갈 수 있기 때무
	C : Reservation 이 GroupReservation을 상속한다 해서 List<Reservation>이 List<GroupReservation>과 상속관계에 있지 않기 때문
	
	3. 요구사항을 만족하도록 전체 main()을 수정해라. 반드시 extends, super를 활용해야 하며, 단체 예약의 ID가 정상 출력되어야 해. (5점)
	문제 자체가 이상한데
	
	주의: 이 문제에는 컴파일 오류뿐 아니라, 컴파일은 되지만 실행 순서에 따라 예외가 발생할 수 있는 코드도 포함되어 있어. 둘을 정확하게 구분해야 해.
    
     */
    
}