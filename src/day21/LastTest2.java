package day21;

import java.time.LocalDate;
import java.util.*;

class LastTest2 {

    public static void main(String[] args) {

    	/*
		요구사항
		- 예약 ID는 중복될 수 없다.
		- 중복 ID가 들어오면 최초 예약을 유지한다.
		- 인원 오름차순으로 정렬한다.
		- 인원이 같으면 예약 ID 오름차순으로 정렬한다.
		- 외부에 제공한 목록은 수정할 수 없어야 한다.
		- 이후 내부 원본 리스트가 변경되어도 외부 목록의 내용은 유지되어야 한다.
		
    	 */
    	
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

        // TODO 1:
        // 예약 ID를 Key로 사용해 중복 제거
        // 동일 ID가 있으면 최초 예약 유지
        for(Reservation r : input) {
        	byId.putIfAbsent(r.getId(), r);
        }

        // TODO 2:
        // byId의 Value를 이용해
        // List<Reservation> result 생성
        List<Reservation> result = new ArrayList<Reservation>(byId.values());
        

        // TODO 3:
        // result 정렬
        // 1차: 인원 오름차순
        // 2차: 예약 ID 오름차순
        Comparator<Reservation> comparator = Comparator.comparingInt(Reservation::getPeople)
        		.thenComparing(Reservation::getId);
        result.sort(comparator);

        // TODO 4:
        // List<Reservation> readOnly 생성
        // - result와 독립적인 리스트
        // - 수정 불가
        List<Reservation> readOnly = Collections.unmodifiableList(new ArrayList<>(result));

        result.add(
            new Reservation("R99", "Test", date, 10)
        );

        System.out.println(result);
        System.out.println(readOnly);

        try {
            readOnly.add(
                new Reservation("R88", "Test", date, 1)
            );
        } catch (UnsupportedOperationException e) {
            System.out.println("READ_ONLY_ERROR");
        }
        
        /*
        
        답할 것:
		1. TODO 1~4를 직접 구현해라.
		
		2. 출력되는 전체 3줄을 작성해라.
		[R01(3), R03(5), R02(3), R05(3), R04(2), R99(10)]
		[R01(3), R03(5), R02(3), R05(3), R04(2)]
		READ_ONLY_ERROR
		
		3. TreeMap<Integer, Reservation>에 인원을 Key로 사용하면 왜 요구사항을 충족하지 못하는가?
		우선 인원수로 중복을 체크해서 중복 Id가 들어오면 중복 처리가 불가능함
		
		4. Comparator.comparing(Reservation::getId)만 사용하면 어떤 정렬 조건이 누락되는가?
		인원 오름차순 정렬이 누락
		
		5. 다음 두 코드 중 어떤 코드가 수정 불가 스냅샷을 만드는가? 각각 이유를 설명해라.
		
		A
		List<Reservation> readOnly =
		    new ArrayList<>(
		        Collections.unmodifiableList(result)
		    );
		
		
		B
		List<Reservation> readOnly =
		    Collections.unmodifiableList(
		        new ArrayList<>(result)
		);
		
		B
		A는 new ArrayList 객체를 생성하며 내부에 내용을 수정 불가 스냅샷을 만드는데
		B는 수정 불가 스냅샷을 만들고 그 내부에 새로운 객체를 넣기 때문.
		
		6. 위 정렬 기준을 TreeSet에 사용했을 때, 같은 예약 ID라도 인원이 다르면 두 개의 요소로 저장될 수 있는가? 이유는?
        Set은 중복제거를 안하기 때문에 인원이 다르면 두 개의 요소를 저장할 수 있음
        
         */
        
    }
}