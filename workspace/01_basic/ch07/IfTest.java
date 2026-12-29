package ch07;

public class IfTest {
    public void main(String[] args) {
        int num = 23;

        // 3의 배수 판별, if만 사용
//        if (num % 3 == 0) {
//            System.out.println(num + ": 3의 배수입니다.");
//        }
//
//        if (num % 3 != 0) {
//            System.out.println(num + ": 3의 배수가 아닙니다.");
//        }

        // 3의 배수 판별, if-else 사용
//        if (num % 3 == 0) {
//            System.out.println(num + ": 3의 배수입니다.");
//        } else {
//            System.out.println(num + ": 3의 배수가 아닙니다.");
//        }

        // 3의 배수 판별, 아닌 경우 홀짝 판별(1)
//        if (num % 3 == 0) {
//            System.out.println(num + ": 3의 배수입니다.");
//        } else {
//            if (num % 2 == 0) {
//                System.out.println(num + ": 짝수입니다.");
//            } else {
//                System.out.println(num + ": 홀수입니다.");
//            }
//        }

        // 3의 배수 판별, 아닌 경우 홀짝 판별(2)
        if (num % 3 == 0) {
            System.out.println(num + ": 3의 배수입니다.");
        } else if (num % 2 == 0) {
            System.out.println(num + ": 짝수입니다.");
        } else {
            System.out.println(num + ": 홀수입니다.");
        }
    }
}