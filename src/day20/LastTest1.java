package day20;

import java.util.*;

class LastTest1 {

    public static void main(String[] args) {

        List<Integer> numbers =
            new ArrayList<>(
                Arrays.asList(40, 10, 30, 20)
            );

        // TODO 1:
        // 오름차순 정렬

        System.out.println("numbers1 : " + numbers);

        Collections.sort(numbers);
        //Comparator.reverseOrder()
        System.out.println("numbers2 : " + numbers);
        
        // TODO 2:
        // 30을 이진 탐색해 인덱스 출력
        System.out.println("numbers3 : "+Collections.binarySearch(numbers, 30));
        
        
        // TODO 3:
        // 현재 리스트의 순서를 뒤집기

        Collections.reverse(numbers);
        
        System.out.println(numbers);
        // TODO 4:
        // 내림차순 Comparator를 전달하여
        // 30을 이진 탐색해 인덱스 출력
        
        System.out.println( Collections.binarySearch(numbers, 30 , Comparator.reverseOrder()));
        
        /*
        
		1. TODO 1~4를 구현해라.
		
		
		2. 전체 출력 4줄을 작성해라.
		[10, 20, 30, 40]
		2
		[40, 30, 20, 10]
		1
		
		3. Collections.reverse()가 리스트를 내림차순으로 정렬하는 메서드인가? 이유는?
		정렬하는 메서드가 아닌 기존 요소들의 순서를 역순으로 바꾸는 메서드
		
		4. 오름차순 리스트와 내림차순 리스트에서 binarySearch()에 전달하는 비교 기준이 달라야 하는 이유는?
		리스트가 오름차순 으로 정렬이 되어있는지 내림차순으로 정렬이 되어있는지 검색에 동일한 기준이여야함
		이유는 중간 요소와 비교해서 탐색할 구간의 절반을 버리는 알고리즘이기 때문
		
		5. 정렬된 ArrayList에서 이진 탐색 1회의 시간 복잡도는 얼마인가? 왜 그런가?
		O(log n) 
		이유는 이진 탐색은 매 단계 범위를 대략 절반씩 줄여가면서 탐색하기 때문
		
		6. 정렬되지 않은 n개의 데이터를 Collections.sort()로 정렬한 뒤 이진 탐색 1회를 실행한다면, 전체 시간 복잡도는 일반적으로 얼마인가?
		O(n)
		
        
         */
        
        
    }
    
    
}