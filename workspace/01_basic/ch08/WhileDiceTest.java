package ch08;

public class WhileDiceTest {
    public static void main(String[] args) {
        int num = 0; //주사위 숫자
        int count = 0; //던진 횟수

        while(num != 6){ //주사위 숫자가 6이 될때까지
            //주사위 던지기
            count++;
            num = (int)(Math.random() * 6) + 1;
        }
        System.out.println(count + "번 던져서 6이 나왔습니다.");
    }
}
