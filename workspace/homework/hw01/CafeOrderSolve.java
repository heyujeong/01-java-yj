package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 이곳에 코드를 작성하세요.
        int totalPrice = 0;

        // 메뉴 주문 받기
        while (true) {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력: ");
            int order = scanner.nextInt();

            if (order == 0) {
                break;
            }

            int price = switch (order) {
                case 1 -> 3000;
                case 2 -> 3500;
                case 3 -> 4000;
                default -> 0;
            };

            if (price == 0) {
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            System.out.print("수량 입력: ");
            int quantity = scanner.nextInt();

            if (quantity < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            totalPrice += price * quantity;

        }

        // 할인 금액 계산
        int discountPrice = 0;
        if (totalPrice >= 15000) {
            discountPrice = totalPrice / 10;
        }

        System.out.printf("총 주문 금액: %d원\n 할인 금액: %d원\n 최종 결제 금액: %d원", totalPrice, discountPrice, totalPrice-discountPrice);
    }

}
