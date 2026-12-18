package day24;

class Test3 {

    static class ReservationScore
            implements Comparable<ReservationScore> {

        private final String id;
        private final int score;

        ReservationScore(String id, int score) {
            this.id = id;
            this.score = score;
        }

        String getId() {
            return id;
        }

        int getScore() {
            return score;
        }

        @Override
        public int compareTo(ReservationScore other) {
            // TODO 1:
            // score를 먼저 비교
            //
            // 점수가 같다면 id를 비교
            //
            // 점수가 높은 객체가
            // compareTo에서 양수를 반환하도록 구현
        	/*
        	if(this.score > other.getScore()) {
        		return 1;
        	}else if(this.score == other.getScore()) {
        		return this.id.compareTo(other.getId()) >= 0 ? 1 : -1;
        	}else {
        		return -1;
        	}
        	*/
            int scoreResult =
                Integer.compare(this.score, other.score);

            if (scoreResult != 0) {
                return scoreResult;
            }

            return this.id.compareTo(other.id);
        }
    }

    // TODO 2:
    // static 지네릭 메서드 max() 작성
    //
    // - T는 Comparable<T>를 구현한 타입
    // - T 타입 매개변수 a, b를 받음
    // - compareTo()로 비교
    // - 큰 값을 반환
    // - 비교 결과가 0이면 a를 반환
    static <T extends Comparable<T>> T max(T a, T b){
    	return a.compareTo(b) >= 0 ? a : b;    	
    }
    
    public static void main(String[] args) {

        ReservationScore r01 =
            new ReservationScore("R01", 80);

        ReservationScore r02 =
            new ReservationScore("R02", 80);

        ReservationScore r03 =
            new ReservationScore("R03", 90);

        // TODO 3:
        // max(10, 20) 결과 출력
        System.out.println(max(10, 20));
        
        // TODO 4:
        // max("R02", "R10") 결과 출력
        System.out.println(max("R02", "R10"));
        
        // TODO 5:
        // max(r01, r02)로 선택된
        // 예약의 ID 출력
        System.out.println(max(r01, r02).getId());
        
        // TODO 6:
        // max(r02, r03)로 선택된
        // 예약의 ID 출력
        System.out.println(max(r02, r03).getId());
    }
    
    /*
    실무 상황
	예약 시스템에서 예약별 우선순위 점수를 계산하고 있어.
	
	우선순위를 비교하는 규칙은 다음과 같아.
	1. 점수(score)가 높을수록 우선순위가 높다.
	2. 점수가 같으면 예약 ID를 사전식으로 비교한다.
	3. 사전식으로 더 뒤에 오는 ID의 우선순위가 높다.
	예를 들어 R01(80)과 R02(80) 중에는 R02가 더 높은 우선순위를 가져.
	
	답할 것
	1. TODO 1~6을 구현해라. (14점)
	
	2. 전체 출력 결과 4줄을 작성해라. (4점)
	20
	R10
	R02
	R03

	3. <T extends Comparable<T>>를 사용하는 이유를 설명해라. (3점)
	항상 a, b가 비교가 가능한 타입으로 변수가 들어오는게 확실하지 않으니 Comparable을 구현한 타입으로 제한을 해 비교구문을 사용하도록 했기떄문
	
	4. max() 내부에서 a > b가 아닌 a.compareTo(b)를 사용하는 이유는? (2점)
	a, b가 > 연산자로 비교가 될 타입인지 확실하지 않고 <T extends Comparable<T>>선언으로 Comparable을 구현한 타입으로만 제한했기 때문
	
	5. ReservationScore가 Comparable을 구현하지 않았다면 max(r01, r02)를 호출할 수 있는가? 이유는? (2점)
	구현하지 않았다면 max(r01, r02) 호출 불가능
	왜냐하면 max메서드에 T extends Comparable<T>로 선언했기 때문
	
	이 문제에서는 비교 규칙과 지네릭 타입 제한을 분리해서 이해하는 것이 중요해

     */
    
}