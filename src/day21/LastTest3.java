package day21;

import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

class LastTest3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			Queue<String> queue = new ArrayDeque<>();
	
			// TODO 1:
			// R01, R02 순서대로 Queue에 추가
			queue.offer("R01");
			queue.offer("R02");
			// TODO 2:
			// 맨 앞 요소를 제거하지 않고 출력
			System.out.println(queue.peek());			
			
			// TODO 3:
			// 맨 앞 요소를 꺼내면서 출력
			System.out.println(queue.poll());
	
			// TODO 4:
			// 현재 맨 앞 요소 출력
			System.out.println(queue.peek());
			
			/*
			1. TODO 1~4를 구현하고 출력 3줄을 작성해라.
			
			2. offer(), poll(), peek()의 차이를 각각 설명해라.
			offer()는 요소를 Queue에 삽입 삽입 가능 여부를 boolean으로 반환
			poll()은 맨앞부분을 return 후 제거 
			peek()은 맨앞부분을 return 
			
			3. VIP 등급이 높은 예약을 먼저 처리해야 한다면 ArrayDeque 대신 어떤 컬렉션을 고려할 수 있는가? 이유는?
			PriorityQueue 우선순위큐로 우선순위를 정할 수 있기 때문
			 */
		
			TreeMap<LocalDate, List<Reservation>> bookings =
			    new TreeMap<>();

			LocalDate day1 = LocalDate.of(2026, 11, 21);
			LocalDate day2 = LocalDate.of(2026, 11, 22);
			LocalDate day3 = LocalDate.of(2026, 11, 23);

			// bookings에는 day1, day2, day3가
			// 모두 Key로 저장되어 있다고 가정
			System.out.println(bookings.subMap(day1, true , day3, true).keySet());
			/*
			4. subMap()을 이용해 day1부터 day2까지 양쪽 날짜를 포함하는 Key 목록만 출력하는 코드를 작성해라.
			
			 */
			/*
			if (!map.containsKey("R01")) { map.put("R01", reservation); }
			
			두 스레드가 동시에 위 코드를 실행할 때 최초 예약이 덮어써질 수 있는 과정을 순서대로 설명해라.
			A스레드가 containsKey 메서드 실행 후 
			true 로 내부들어갔을 떄 
			B스레드가 containsKey 메서드 실행 해 
			true 로 내부에 들어가고
			A스레드가 put으로 R01 에 reservation 넣었는데 
			B가 put으로 R01에 디른 값을 넣을 수 있음
			개별 메서드가 동기화되어 있더라도 이 문제가 발생할 수 있는 이유와, 공유 ConcurrentHashMap에서 원자적으로 최초 값만 등록할 때 사용할 수 있는 메서드를 작성해라.
			확인메서드와 put메서드가 하나의 원자적 작업으로 처리되지 않기 때문
			putIfAbsent
			
			 */
			
	}

}
