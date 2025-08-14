//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Series Seriesmanager = new Series();
        displaywelcomeMessage();

    while (true){
        Seriesmanager.displayMainMenu();
        int choice= Seriesmanager.getMenuchoice();
        switch (choice){
            case 1:
                Seriesmanager.CaptureSeries();
                break;
            case 2:
                Seriesmanager.SearchSeries();
                break;
            case 3:
                Seriesmanager.updateSeries();
                break;
            case 4:
                Seriesmanager.DeleteSeries();
                break;
            case 5:
                Seriesmanager.SeriesReport();
                break;
            case 6:
                Seriesmanager.exitseriesApplication();
                break;
            default:
                System.out.println("invalid option");
        }
        pauseforUser();

        }
    }
    private static void displaywelcomeMessage(){
        System.out.println("==========================");
        System.out.print("     TV SERies management System");
        System.out.println("==================================");
        System.out.println("welcome to the tv series management");
        System.out.println("developed for streaming company");
        System.out.println("==========================");
        System.out.println();
    }
    private static void pauseforUser(){
        System.out.println("\nPress enter to continue ...");
        try {
            System.in.read();
        }catch (Exception e){



        }
    }
}