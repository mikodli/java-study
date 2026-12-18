package day24;

class ReTest1 {

    static class ReservationScore
            implements Comparable<ReservationScore> {

        private final String id;
        private final int score;

        ReservationScore(String id, int score) {
            this.id = id;
            this.score = score;
        }

        @Override
        public int compareTo(ReservationScore other) {

            // TODO 1:
            // score를 먼저 비교한다.
            // score가 같으면 id를 비교한다.
            // 두 값이 모두 같으면 0이 반환되도록 구현한다.
        	int compareResult = Integer.compare(this.score, other.score);
        	
        	if(compareResult != 0) {
        		return compareResult;
        	}
        	
        	return this.id.compareTo(other.id);
        }
    }

    public static void main(String[] args) {

        ReservationScore a =
            new ReservationScore("R01", 80);

        ReservationScore b =
            new ReservationScore("R01", 80);

        ReservationScore c =
            new ReservationScore("R02", 80);

        ReservationScore d =
            new ReservationScore("R01", 90);

        System.out.println(a.compareTo(b));
        System.out.println(a.compareTo(c));
        System.out.println(d.compareTo(a));
        System.out.println(a.compareTo(a));
        
        /*
        
		1. TODO 1을 구현해라.
		
		compareTo() 메서드만 완성해서 제출하면 돼. 기존 throw 문은 삭제해.
		
		2. 출력 결과 4줄을 순서대로 작성해라.
		0
		-1
		1
		0
		
		양수와 음수는 1, -1처럼 작성해도 돼. 다만 실제 구현이 반환하는 값을 기준으로 적어야 해.
		
		3. 다음 두 가지를 설명해라.
		- a.compareTo(a)가 반드시 0이어야 하는 이유는?
		왜냐하면 비교군 score가 같아서 0이 반환되고 그래서 return compareTo했을때 score 도 동일하기때문
		
		- compareTo()에서 같은 비교 기준의 두 객체에 대해 1을 반환하면 TreeSet에서 어떤 문제가 생길 수 있는가?
        중복 예약같은게 발생할 수 잇음
        
         */
        
    }
}