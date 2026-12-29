package ch07;

public class SwitchTest {
    public static void main(String[] args){
        int month = 9;

        //vo1
        switch(month){
            case 1:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            case 2:
                System.out.println(month + "월의 마지막 날은 29일 입니다.");
            case 3:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            case 4:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
            case 5:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            case 6:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
            case 7:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            case 8:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            case 9:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
            case 10:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
            case 12:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");

        }
        // v2
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println(month + "일의 마지막 날은 31일 입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "일의 마지막 날은 30일 입니다.");
                break;
            case 2:
                System.out.println(month + "일의 마지막 날은 28일 입니다.");
                break;
        }

        // v3
        switch (month) {
            case 2:
                System.out.println(month + "일의 마지막 날은 28일 입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "일의 마지막 날은 30일 입니다.");
                break;
            default:
                System.out.println(month + "일의 마지막 날은 31일 입니다.");
                break;
        }
    }
}
