package day23;

import java.util.*;

class Test4 {

    static class Reservation {

        private String id;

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
    // copyReservations() 메서드 구현
    //
    // source:
    // Reservation 또는 하위 타입의 리스트
    //
    // destination:
    // Reservation을 저장할 수 있는 리스트
    //
    // source의 모든 예약을 destination에 추가
    //
    // 반드시 extends, super 와일드카드 활용
    
    static void copyReservations(List<? extends Reservation> source , List<? super Reservation> destination) {	
    	for(Reservation r : source) {
    		destination.add(r);
    	}
    }
    // TODO 2:
    // printReservationIds() 메서드 구현
    //
    // Reservation 또는 하위 타입 리스트를 받아
    // 모든 예약 ID 출력
    static void printReservationIds(List<? extends Reservation> list) {
    	for(Reservation r : list) {
    		System.out.println(r.getId());
    	}
    }
    
    public static void main(String[] args) {

        List<GroupReservation> groups = new ArrayList<>();

        groups.add(new GroupReservation("G01"));
        groups.add(new GroupReservation("G02"));

        List<Reservation> reservations = new ArrayList<>();
        reservations.add(new Reservation("R01"));

        List<Object> archive = new ArrayList<>();

        // TODO 3:
        // groups의 예약을 reservations로 복사
        copyReservations(groups, reservations);
        
        // TODO 4:
        // reservations의 예약을 archive로 복사
        copyReservations(reservations, archive);
        
        // TODO 5:
        // reservations의 모든 예약 ID 출력
        printReservationIds(reservations);
        
        // TODO 6:
        // reservations의 크기 출력
        System.out.println(reservations.size());
        
        // TODO 7:
        // archive의 크기 출력
        System.out.println(archive.size());
        
    }
    
    /*

	1. TODO 1~7을 구현하고 출력 결과를 순서대로 작성해라. (15점)
	R01
	G01
	G02
	3
	3

	2. copyReservations()의 source에는 왜 extends를, destination에는 왜 super를 사용해야 하는가? (4점)
	source 는 출력을 하기위한것으로 extends 가 유리하고 destination은 입력하는 용도로 super 사용이 용이하다.
	
	3. List<GroupReservation>을 List<Reservation>에 직접 대입할 수 없는데, copyReservations(groups, reservations)는 가능한 이유는? (3점)
	왜냐하면 copyReservations의 매개변수를 타입변수 List<? extends Reservation> , List<? super Reservation> 으로 선언했기 때문
	
	4. 이번 코드는 객체를 복제하는 깊은 복사(Deep Copy)인가, 아니면 기존 객체의 참조를 다른 리스트에 추가하는 방식인가? 이유를 설명해라. (3점)
	얕은 복사 왜냐하면 
	for(Reservation r : source) {
    		destination.add(r);
    }
    기존 잭체를 add해서 복사했기 때문
     */
    
}