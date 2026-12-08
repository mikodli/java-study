package day20;

import java.util.*;

class LastTest3 {

    public static void main(String[] args) {

        List<String> original =
            new ArrayList<>(
                Arrays.asList("Kim", "Lee")
            );

        List<String> syncList =
            Collections.synchronizedList(original);

        syncList.add("Park");

        original.add("Choi");

        // TODO 1:
        // syncList를 안전하게 순회하도록
        // synchronized 블록 작성
        // 모든 이름을 한 줄씩 출력
        
        synchronized (syncList) {
			for(String st : syncList) {
				System.out.println(st);
			}
		}
        /*
        
        }

		1. TODO 1을 구현해라.
		
		
		2. synchronizedList()는 새로운 독립 리스트를 생성하는가, 원본을 감싼 래퍼를 반환하는가?
		원본을 감싼 래퍼를 반환
		
		3. 여러 스레드가 접근할 때 syncList.add()와 original.add()는 동기화 측면에서 어떻게 다른가?
		syncList는 원본을 감싸는 래퍼라 syncList.add()는 동기화 래퍼를 통과함
		original.add()는 동기화 래퍼를 우회해서 원본에 직접 접근하기떄문에 데이터 오류가 발생가능
		
		4. 개별 메서드가 동기화되어 있어도 다음 코드에서 중복 데이터가 발생할 수 있는 이유는? 스레드 A와 B의 실행 순서로 설명해라.
		if (!syncList.contains("Kim")) {
		    syncList.add("Kim");
		}
		두 스레드가 동시에 실행하면 A contains 확인 후 
		B contains 확인 후
		A add
		B add 
		그럼 동일한 add가 발생할 수 있음
        
        5. **경쟁 상태(Race Condition)**와 **교착상태(Deadlock)**는 어떻게 다른가?
        경쟁상태 : 실행 순서에 따라 결과가 달라지는 문제
        교착상태 : 둘 이상의 실행 흐름이 서로 필요한 락 등을 기다려 진행하지 못하는 문제
        
         */
        
    }
    
    /*
    
		Part B — 실무 자료구조 선택
		딸기농장의 예약 관리 기능을 개발한다고 가정하자.
		
		다음 요구사항에 적합한 자료구조를 선택해 봐.
		요구사항	직접 작성할 자료구조
		
		1. 예약 접수 순서대로 먼저 들어온 요청 처리(FIFO)	Queue + ArrayDeque : offer(), poll()로 효율적인 FIFO처리
		 
		2. 예약 고객 ID의 중복 여부를 빠르게 검사	? HashSet : 평균 O(1)의 존재 여부 검사
		
		3. 예약 ID로 예약 객체 조회	? HashMap : Key 기반 평균 O(1) 조회
		
		4. 예약 날짜를 기준으로 정렬하고 날짜 범위 검색	? TreeMap : Key 정렬 유지 및 범위 조회
		
		5. 예약 ID 중복을 제거하면서 최초 입력 순서 유지	? LinkedHashSet : set으로 중복 제거 및 LinkedHash로 최초 삽입 순서 유지
		
		
		답할 것:
		6. 각 요구사항에 사용할 자료구조와 선택 이유를 작성해라.
		7. 예약 접수 순서 처리에 ArrayList.remove(0)을 반복 사용하는 방식보다 ArrayDeque.poll()이 일반적으로 유리한 이유를 시간 복잡도와 내부 구조로 설명해라.
    	ArrayList 는 remove(0)을 하면 뒤쪽 요소들의 참조값을 이동시켜야함 O(n)
    	ARrayDeque.poll()은 poll()시에 그냥 맨앞 요소만 빠지기 떄문에 O(1)
    	
    
     */
    
}