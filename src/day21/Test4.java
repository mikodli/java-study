package day21;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

class Test4 {

    public static void main(String[] args) {

        List<String> requests = Arrays.asList(
            "R01", "R02", "R01",
            "R03", "R02", "R04"
        );

        // TODO 1:
        // 중복 예약 ID를 제거하면서
        // 최초 등장 순서를 유지하는
        // Set<String> unique 생성
        Set<String> unique = new LinkedHashSet<String>(requests);        
        
        // TODO 2:
        // unique의 요소를 이용해
        // FIFO 방식으로 처리할
        // Queue<String> queue 생성
        //Queue<String> queue = new ConcurrentLinkedQueue<>(unique);
        Queue<String> queue = new ArrayDeque<String>();
        
        // TODO 3:
        // unique 출력
        System.out.println(unique.toString());

        // TODO 4:
        // queue가 비어 있을 때까지
        // 예약 ID를 하나씩 꺼내 출력
        while(!queue.isEmpty()) {
        	System.out.println(queue.poll());
        }
        
        
        
        /*

		1. TODO 1~4를 구현해라.
		2. unique 출력 1줄과 Queue에서 꺼내는 예약 ID 4줄을 작성해라.
		
		
		3. HashSet 대신 LinkedHashSet을 사용하는 이유는?
		최초 등장 순서를 유지하기 위해서.
		
		4. ArrayDeque에서 offer()·poll()·peek()의 역할은?
		offer()는 요소를 Queue에 삽입 삽입 가능 여부를 boolean으로 반환
		poll()은 맨앞부분을 return 후 제거 
		peek()은 맨앞부분을 return 
		
		5. ArrayList.remove(0)을 반복하는 방식과 ArrayDeque.poll()을 반복하는 방식의 시간 복잡도를 비교해라.
		ArrayList.remove(0)시에 뒤에 모든 객체들의 인덱스가 -1처리를 해야되서 O(n)
		ArrayDeque.poll()은 빼기만 하면되서 O(1)
		
		6. 예약을 접수 순서가 아닌 VIP 우선순위로 처리하려면 어떤 자료구조가 적합한가?
		TreeMap
		* PriorityQueue
		
		7. Queue는 클래스인가, 인터페이스인가? ArrayDeque와의 관계를 설명해라.
        Queue는 인터페이스 ArrayDeque는 Deque 인터페이스를 구현한 클래스이며, Deque는 Queue를 확장하므로 ArrayDeque를 Queue 타입으로 사용할 수 있다.
        
        */
        
    }
}