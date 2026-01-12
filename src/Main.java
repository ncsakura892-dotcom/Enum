import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        for (Day day : Day.values()) {
            System.out.println(day);
        }
        ;
        System.out.println("   ");
        System.out.println(Day.valueOf("MONDAY"));




        System.out.println(Day.FRIDAY.toString());

    }
}