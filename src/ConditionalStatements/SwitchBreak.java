package ConditionalStatements;

public class SwitchBreak {
    static void main(String[] args) {
        int Day = 2;

        switch (Day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
            default:
                System.out.println("invalid");
                break;
        }

    }
}
