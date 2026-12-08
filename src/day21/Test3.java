package day21;

import java.time.LocalDate;
import java.util.*;

class Test3 {

    public static void main(String[] args) {

        LocalDate date =
            LocalDate.of(2026, 11, 21);

        List<Reservation> input = new ArrayList<>(
            Arrays.asList(
                new Reservation("R02", "Lee", date, 3),
                new Reservation("R01", "Kim", date, 3),
                new Reservation("R04", "Choi", date, 2),
                new Reservation("R03", "Park", date, 5)
            )
        );

        // TODO 1:
        // 인원 오름차순
        // 인원이 같으면 ID 오름차순
        // Comparator<Reservation> 생성
        Comparator<Reservation> comparator = Comparator.comparingInt(Reservation::getPeople)
        		.thenComparing(Reservation::getId);
        
        // TODO 2:
        // 위 Comparator로 input 정렬
        input.sort(comparator);
        
        
        System.out.println(input);

        TreeSet<Reservation> wrongSet =
            new TreeSet<>(
                Comparator.comparingInt(
                    Reservation::getPeople
                )
            );

        wrongSet.addAll(input);

        System.out.println(wrongSet.size());
        // TODO 3:
        // 인원이 같더라도 ID가 다르면
        // 서로 다른 예약으로 구분하는
        // TreeSet<Reservation> correctSet 생성
        TreeSet<Reservation> correctSet = new TreeSet<>(Comparator.comparingInt(Reservation::getPeople)
        		.thenComparing(Reservation::getId));
        
        
        // TODO 4:
        // correctSet에 input 전체 추가 후
        // 전체 요소 출력
        correctSet.addAll(input);
        System.out.println(correctSet.toString());
        
        /*

		1. TODO 1~4를 구현해라.
		
		
		2. 출력 3줄을 작성해라.
		[R04(2), R01(3), R02(3), R03(5)]
		3
		[R04(2), R01(3), R02(3), R03(5)]
		
		3. wrongSet에서 일부 예약이 사라지는 이유는?
		key가 같은지 비교하는 Comparator의 비교부분을 getPeople로 해서 동일한 인원수이면 같은 key로 보고 중복처리하기 때문
		
		4. TreeSet에서 두 객체의 중복을 판단하는 기준은 무엇인가?
		CompareTo(), Comparator의 비교결과가 0이면 중복
		
		5. HashSet과 TreeSet의 중복 판단 기준을 비교해라.
		HashSet은 해시값으로 저장 위치를 찾고, 같은 해시를 가진 후보와 equals()를 비교하여 동일한 요소인지 판단한다.
		TreeSet은 CompareTo()나 Comparator의 비교결과가 0이면 중복처리
		
		6. Comparator.comparingInt()와 thenComparing()은 각각 어떤 역할인가?
		comparingInt()에서 Int값 비교로 0이나면 중복이고 thenComparing()은 중복일 시 두번째 thenComparing() 부분을 비교하는 역할
		모든 비교 기준을 적용한 최종 결과가 0이어야 같은 요소로 판단
		
		7. 동일한 예약 ID의 인원수가 서로 달라질 수 있는 상황에서, 위 Comparator만으로 예약 ID의 유일성을 보장할 수 있는가? 이유를 설명해라.
        Comparator만으로는 예약 ID의 유일성을 보장할 수 없음 우선 인원수로 중복을 체크한 뒤 ID로 중복체크하는데 인원부터 다르면 더이상 ID 비교를 하지 않기 때문에 
        같은 ID가 예약될 수 있다.
        
         */
    }
}