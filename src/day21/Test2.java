package day21;

import java.time.LocalDate;
import java.util.*;

class Test2 {

    public static void main(String[] args) {

        LocalDate day1 = LocalDate.of(2026, 11, 21);
        LocalDate day2 = LocalDate.of(2026, 11, 22);
        LocalDate day3 = LocalDate.of(2026, 11, 23);

        List<Reservation> input = Arrays.asList(
            new Reservation("R01", "Kim", day1, 3),
            new Reservation("R02", "Lee", day1, 2),
            new Reservation("R03", "Park", day2, 4),
            new Reservation("R04", "Choi", day3, 2),
            new Reservation("R05", "Han", day2, 3)
        );

        TreeMap<LocalDate, List<Reservation>> bookings =
            new TreeMap<>();

        // TODO 1:
        // computeIfAbsent()를 사용해
        // 날짜별 예약 목록 생성 및 저장
        for(Reservation r : input) {
        	bookings.computeIfAbsent(r.getDate() , key -> new ArrayList<>()).add(r);
        }
        
        // TODO 2:
        // day1의 전체 예약 목록 출력
        System.out.println(bookings.get(day1));
        

        // TODO 3:
        // day2의 전체 예약 목록 출력
        System.out.println(bookings.get(day2));

        // TODO 4:
        // day1부터 day2까지 포함하는
        // 예약 날짜의 Key 목록 출력
        // subMap()을 사용할 것
        System.out.println(
        		bookings.subMap(day1, true, day2, true).keySet()
        );
        
        
        /*
        
        요구사항
		- 같은 날짜에 여러 예약을 저장할 수 있어야 한다.
		- 날짜 Key는 오름차순으로 유지한다.
		- 날짜 범위 조회가 가능해야 한다.

		1. TODO 1~4를 구현해라.
		
		
		2. 출력 3줄을 작성해라.
		[R01(3), R02(2)]
		[R03(4), R05(3)]
		{2026-11-21=[R01(3), R02(2)], 2026-11-22=[R03(4), R05(3)]}
		
		3. 위 데이터 5건을 처리하는 동안 new ArrayList<>()가 몇 번 실행되는가?
		3번
		
		4. 이미 존재하는 날짜를 computeIfAbsent()로 조회하면 람다식이 다시 실행되는가?
		람다식은 실행되지 않는다.
		
		5. computeIfAbsent() 뒤에 .add(reservation)을 호출하면 어떤 객체에 예약이 추가되는가?
		bookings에 있는 value List<Reservation>에 예약이 추가
		
		6. TreeMap<LocalDate, Reservation> 대신 TreeMap<LocalDate, List<Reservation>>를 사용하는 이유는?
		같은 날짜에 여러예약을 저장하기 위해
		
		7. 날짜별 조회·삽입을 수행하는 TreeMap 연산의 일반적인 시간 복잡도는?
        O(log n)
        
         */
    }
}