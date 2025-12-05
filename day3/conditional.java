package day3;
import java.util.*;

public class conditional {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int age = Sc.nextInt();

        if(age>18){
            System.err.println("adult");
        } else {
            System.err.println("no adult");
        }
    }
}
