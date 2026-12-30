package ch08;

public class ForSolve {
    public static void main(String[] args) {
        // 1~100까지의 합계
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("1부터 100까지의 합계 : " + sum);
        // 1~100까지 홀수 합계
        int oddSum = 0;
        for (int i = 1; i <= 100; i += 2) {
            oddSum += i;
        }
        System.out.println("1부터 100까지 홀수의 합계 : " + oddSum);
        // 1~100까지 짝수 합계
        int evenSum = 0;
        for (int i = 2; i <= 100; i += 2) {
            evenSum += i;
        }
        System.out.println("1부터 100까지 짝수의 합계 : " + evenSum);

        //v02
//        int sum = 0;
//        int oddSum = 0;
//        int evenSum = 0;
//        for(int i = 1; i<=100; i++){
//            sum += i;
//            if (i % 2 == 0) {
//                evenSum += i;
//            } else {
//                oddSum += i;
//            }
//        }
//        System.out.println("1부터 100까지의 합계 : " + sum);
//        System.out.println("1부터 100까지 홀수의 합계 : " + oddSum);
//        System.out.println("1부터 100까지 짝수의 합계 : " + evenSum);
    }

}
