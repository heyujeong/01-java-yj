package ch08;

//2단부터 9단 출력
public class ForGugudanAllTest {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) { // 1~9 행
            for (int k = 2; k <= 9; k++) { // 2~9 단
                System.out.printf("%d X %d = %d\t", k, i, i * k);
            }
            System.out.println();

        }
    }
}
