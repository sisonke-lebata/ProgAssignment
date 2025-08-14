import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ScheduleManager manger= new ScheduleManager();
        System.out.println("===============================");
        System.out.println(" load shedding management System");
        System.out.println("=====================================");
        while (true){
            manger.showMenu();
            int choice = manger.getchoice();
            switch(choice){
                    case 1:
                        manger.addschedules();
                        break;
                case 2:
                    manger.viewAllSchedules();
                    break;
                    case 3:
                        manger.SearchSchedule();
                        break;
                case 4 :
                    manger.GenerateReport();
                case 5:
                    System.out.println("thank you for using the application");
                    System.exit(0);
                    break;
                default:
                    System.out.println("invalid choice");


            }
            System.out.println("\npress enter to continue ....");
            new Scanner(System.in).nextLine();


        }
    }
}