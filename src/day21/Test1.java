package day21;

import java.time.LocalDate;
import java.util.*;

class Test1 {

    public static void main(String[] args) {

        LocalDate date =
            LocalDate.of(2026, 11, 21);

        List<Reservation> input = Arrays.asList(
            new Reservation("R01", "Kim", date, 3),
            new Reservation("R02", "Lee", date, 3),
            new Reservation("R01", "Kim", date, 4),
            new Reservation("R03", "Park", date, 2)
        );

        Map<String, Reservation> byId =
            new HashMap<>();

        // TODO 1:
        // 예약 ID를 Key로 중복 제거
        // 동일 ID가 들어오면 최초 예약 유지
        for(Reservation r: input) {
        	byId.putIfAbsent(r.getId(), r);
        }
        
        // TODO 2:
        // 전체 예약 건수 출력
        System.out.println(byId.size());

        // TODO 3:
        // R01의 예약 객체 출력
        System.out.println(byId.get("R01"));

        // TODO 4:
        // R04가 존재하는지 출력
        System.out.println(byId.containsKey("R04"));
        
        
        /*

		1. TODO 1~4를 직접 구현해라.
		
		2. 출력되는 3줄을 작성해라.
		3
		R01(3)
		false
		
		3. put()과 putIfAbsent()의 차이는 무엇인가?
		put()은 key가 존재하면 그 key의 value값을 반환 후 value 값을 새로운것으로 덮고
		putIfAbsent()는 Key에 값이 없거나 null이 매핑되어 있을 때만 저장함
		
		4. HashMap에서 예약 ID가 같은지 판단할 때 어떤 과정이 이루어지는가?
		HashMap에서는 Key의 hashCode()를 비교 후 동일할 시 equals() 비교로 비교 후 true 일 시 같은것으로 판단함
		
		5. HashMap을 이용해 n건의 예약을 중복 제거할 때 평균 시간 복잡도는?
		O(n) * O(1);
		
		6. ArrayList.contains()나 반복문으로 기존 ID를 매번 검색하는 방식과 성능을 비교해라.
        ArrayList.contains()는 특정 값을 검색해야되기 때문에 기존 ID를 매번 검색시 O(nlog n) 이고 지금 처럼 반복문일시 O(n)
        * ArrayList.contains()이진 탐색이나 정렬을 수행하지 않고 앞에서부터 값을 비교하는 선형 탐색 O(n)
        
         */
        
    }
}