package day21;

class LastTest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		
		A.
		List<String> requests = ...; // 전체 n건

		List<String> unique = new ArrayList<>();
		
		for (String id : requests) {
		    if (!unique.contains(id)) {
		        unique.add(id);
		    }
		}

		B.
		List<Reservation> requests = ...; // 전체 n건

		Map<String, Reservation> byId = new HashMap<>();
		
		for (Reservation r : requests) {
		    byId.putIfAbsent(r.getId(), r);
		}
		
		C.
		List<Integer> numbers = ...; // 전체 n개

		Collections.sort(numbers);
		
		int index = Collections.binarySearch(numbers, 50);
		
		

		1. 상황 A에서 unique.contains(id) 한 번의 시간 복잡도는? 이미 저장된 서로 다른 ID 수를 k라고 가정해.
		O(k)
		
		2. 상황 A의 전체 시간 복잡도는 n과 k를 이용해 표현하면? 모든 예약 ID가 다르다면 어떻게 되는가?
		O(nk)
		
		3. 상황 B의 putIfAbsent() 한 번과 전체 반복문의 평균 시간 복잡도를 각각 설명해라.
		한 번 : O(1) 키의 해시값으로 버킷 위치를 찾아 하기때문에 평균 시간복잡도는 O(1) , 하지만 한 버킷에 해시가 많이 몰리게 될 경우 시간복잡도는 달라진다. 
		전체 반복문 : O(n) 한번의 putIfAbsent 가 평균 O(1)이고 밖에 반복문으로 n번 돌기떄문에 O(n) O(1) * O(n) = O(n)
		
		4. 상황 C에서 정렬과 이진 탐색 각각의 시간 복잡도, 그리고 전체 시간 복잡도를 작성해라.
		정렬 시간복잡도는 : O(nlog n)
		이진 탐색 각각의 시간 복잡도는 : O(log n)
		
		전체 시간 복잡도는 : O(nlog n)
		
		5. 예약 ID 10만 건 중 중복을 제거할 때 ArrayList 순차 검색보다 HashMap이 일반적으로 효율적인 이유를 면접 답변처럼 설명해라.
		ArrayList는 우선적으로 전 인덱스를 돌아야 하기 때문에 O(n)의 시간복잡도가 기본으로 깔리고 반복문까지 진행하면 O(n2)까지 늘어날 수 있고
		HashMap은 키의 해시값으로 버킷 위치를 찾기 때문에 평균 시간복잡도가 O(1)로 빠르다.
		
		주의: 단일 메서드의 복잡도와 전체 반복문의 복잡도를 반드시 구분해야 해.
		
		
		 */
		
	}

}
