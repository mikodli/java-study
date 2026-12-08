package day21;

import java.time.LocalDate;
import java.util.*;

class Test7 {

    public static void main(String[] args) {

        LocalDate date =
            LocalDate.of(2026, 11, 21);

        List<Reservation> input = Arrays.asList(
            new Reservation("R01", "Kim", date, 3),
            new Reservation("R02", "Lee", date, 3),
            new Reservation("R03", "Park", date, 5),
            new Reservation("R01", "Kim", date, 4),
            new Reservation("R04", "Choi", date, 2),
            new Reservation("R05", "Han", date, 3)
        );

        Map<String, Reservation> byId =
            new HashMap<>();

        for (Reservation r : input) {
            byId.put(r.getId(), r);
        }

        Comparator<Reservation> comparator = Comparator.comparing(Reservation::getId);
        
        TreeMap<Integer, Reservation> byPeople =
            new TreeMap<>();

        for (Reservation r : byId.values()) {
            byPeople.put(r.getPeople(), r);
        }

        List<Reservation> result =
            new ArrayList<>(byPeople.values());

        List<Reservation> readOnly =
            Collections.unmodifiableList(result);

        result.add(
            new Reservation("R99", "Test", date, 10)
        );

        System.out.println(result);
        System.out.println(readOnly);
    }
    
    /*

		요구사항 
		예약 ID 중복을 제거하되 최초 예약을 유지
		인원 오름차순으로 정렬한 뒤 외부에 수정 불가 목록을 제공
		인원이 같으면 예약 ID 오름차순으로 정렬

		1. 위 코드에서 요구사항을 위반하는 문제점 3가지를 찾아 설명해라.
		최초 예약을 유지 위반
		인원이 같으면 예약 ID 오름차순으로 정렬 위반
		인원 오름차순으로 정렬한 뒤 원본이 수정되면 내용이 동일하게 수정되는 목록을 제공으로 위반
		
		2. 동일한 예약 ID를 처음 등록한 정보로 유지하려면 어떤 메서드로 수정해야 하는가?
		putIfAbsent 사용해야함.
		
		3. TreeMap<Integer, Reservation> 구조에 어떤 문제가 있으며, 어떻게 수정하는 것이 적절한가?
		TreeMap<LocalDate, Reservation>
		Map<String, Reservation> byId = new HashMap<>();
		
		for(Reservation r : input) {
			byId.putIfAbsent(r.getId(), r);
		}
		
		List<Reservation> result = new ArrayList<>(byId.values());
		
		4. 인원 오름차순 → 예약 ID 오름차순으로 정렬하도록 Comparator를 작성해라.
		Comparator<Reservation> comparator = Comparator.comparingInt(Reservation::getpeople)
															.thenComparting(Reservation::getId);
		
		5. 외부에 전달하는 목록이 이후 원본 리스트의 추가·삭제에 영향을 받지 않으려면 어떤 코드로 수정해야 하는가? 단, Reservation은 제공된 불변 상태 객체로 가정한다.
		 Collections.unmodifiableList(new ArrayList<>(result))
		
		6. 실제 Spring + PostgreSQL 예약 시스템에서 예약 ID의 유일성을 보장하기 위해 DB에 추가해야 할 제약조건은 무엇인가?
		PRIMARY KEY 또는 UNIQUE 제약조건
		
		7. 여러 스레드가 동일한 Map에 접근할 때 containsKey() 후 put()을 실행하는 방식이 동시성 문제를 일으킬 수 있는 이유는?
    	동기화를 지원하지 않기 때문 
    	* 확인과 저장이 하나의 원자적 작업으로 처리되지 않기 때문
    	
    
     */
    
}