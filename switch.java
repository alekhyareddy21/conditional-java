package day3;
import java.util.*;
public class switch{
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int button = Sc.nextInt();

        switch(button){
            case 1: System.out.println("hello");
            break;
            case 2: System.out.println("namstee");
            break;
            case 3: System.out.println("banjoure");
            break;
            defalut: System.out.println("invalid button");
        }

    }
}

