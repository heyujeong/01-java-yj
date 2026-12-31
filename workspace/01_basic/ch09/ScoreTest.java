package ch09;

//국어, 영어, 수학, 점수를 이용해서 총점과 평균을 계산하시오.
public class ScoreTest {
    public static void main(String[] args) {
        int haruKor = 100;
        int haruEng = 90;
        int haruMath = 85;

        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        //각 학생의 총점과 평균을 출력
        int haruSum = haruKor + haruEng + haruMath;
        double haruAvg = haruSum / 3.0;
        System.out.println("하루의 총점: " + haruSum + ",평균: " + haruAvg);

        int namuSum = namuKor + namuEng + namuMath;
        double namuAvg = namuSum / 3.0;
        System.out.println("나무의 총점: " + namuSum + ",평균: " + namuAvg);

        //반 총점과 평균
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3 * 2.0);
        System.out.println("전체 총점: " + totalSum + ",평균: " + totalAvg);

    }
}
