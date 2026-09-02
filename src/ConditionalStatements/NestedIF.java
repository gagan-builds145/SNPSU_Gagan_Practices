package ConditionalStatements;

public class NestedIF {
    static void main(String[] args) {
        int Age = 20;
        Boolean hasid= true;

        if(Age>18){
            System.out.println("Eligible");
            if(hasid){
                System.out.println("u can enter");
            }
        }

    }
}
