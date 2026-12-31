package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        // 랜덤 숫자 뽑기
        int answer = (int) (Math.random() * 50) + 1;
        int cnt = 0;
//        System.out.println(answer);

        // 숫자 맞히기
        while (true) {
            System.out.print("1~50 사이 숫자 입력: ");
            int guess = scanner.nextInt();

            if (guess > 50 || guess < 1) {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }
            cnt++;
            if (answer > guess) {
                System.out.println("UP");
            } else if (answer < guess) {
                System.out.println("DOWN");
            } else {
                System.out.printf("정답입니다! %d번 만에 맞혔습니다.", cnt);
                break;
            }
        }
    }
}
