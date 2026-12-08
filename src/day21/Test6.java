package day21;

import java.util.*;

class Test6 {

    public static void main(String[] args) {

        List<Integer> people =
            new ArrayList<>(
                Arrays.asList(5, 2, 4, 3)
            );

        // TODO 1:
        // 오름차순 정렬
        Collections.sort(people);
        
        System.out.println(people);

        // TODO 2:
        // 4의 인덱스를 이진 탐색해서 출력
        System.out.println(Collections.binarySearch(people, 4));
        
        // TODO 3:
        // 현재 순서를 뒤집기
        Collections.reverse(people);
        System.out.println(people);

        // TODO 4:
        // 내림차순 Comparator를 사용해
        // 4의 인덱스를 이진 탐색해서 출력
        System.out.println(Collections.binarySearch(people, 4, Comparator.reverseOrder()));

        List<Integer> copied = new ArrayList<>(4);

        // TODO 5:
        // Collections.copy()가 가능하도록
        // copied를 적절하게 초기화할 것
        copied = new ArrayList<>(Arrays.asList(0, 0, 0, 0));
        
        // TODO 6:
        // people을 copied에 복사
        Collections.copy(copied, people);
        
        // TODO 7:
        // Collections.fill()로
        // copied 전체 요소를 0으로 교체
        Collections.fill(people, 0);
        System.out.println(copied);
        System.out.println(people);
        
        /*
        
		1. TODO 1~7을 구현해라.
		
		
		2. 출력 전체 6줄을 작성해라.
		[2, 3, 4, 5]
		2
		[5, 4, 3, 2]
		1
		[5, 4, 3, 2]
		[0, 0, 0, 0]
		
		3. new ArrayList<>(4)의 4는 size인가 capacity인가?
		capacity
		
		4. Collections.copy()를 사용할 때 목적지 리스트가 충족해야 하는 조건은?
		목적지 리스트의 size가 출발지 리스트의 size보다 크거나 같아야 한다.
		
		5. Collections.copy()는 깊은 복사인가, 얕은 복사인가?
		얕은 복사
		
		6. Collections.reverse()는 리스트를 정렬하는가?
		정렬이 아닌 지금 상태의 역순으로 변경
		
		7. n개의 데이터를 정렬한 후 이진 탐색을 한 번 수행할 때 전체 시간 복잡도를 설명해라.
        O(n log n)
        
         */
        
    }
}