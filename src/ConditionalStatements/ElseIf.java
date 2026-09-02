package ConditionalStatements;

public class ElseIf {
    static void main(String[] args) {
        int Mark = 99;
        if(Mark> 90){
            System.out.println("A");
        } else if (Mark>80) {
            System.out.println("B");
        } else if (Mark>70) {
            System.out.println("c");
        }else{
            System.out.println("fail");
        }

    }
}
