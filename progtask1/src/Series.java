import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Series {
    private ArrayList<Seriesmodel>seriesList;
    private Scanner scanner;
    public Series(){
        this.seriesList= new ArrayList<>();
        this.scanner=new Scanner(System.in);
    }
    public void CaptureSeries(){
        System.out.println("\n=================== capture new tv series=========");
        System.out.print("enter series Id");
        String seriesId= scanner.nextLine();
        for (Seriesmodel Series : seriesList){
            if (Series.SeriesID.equals(seriesId)){
                System.out.println("series Id already exists");
                return;
            }
        }
        System.out.print("enter series Name: ");
        String seriesName= scanner.nextLine();
        String seriesAge;
        while (true){
            System.out.print("enter age restriction (2-18)");
            seriesAge= scanner.nextLine();
            try {
                int age = Integer.parseInt(seriesAge);
                if (age>=2 && age<=18) {
                    break;
                }else{
                    System.out.println("invalid age restriction enter a number between 2-18");
                }
            }catch (NumberFormatException e){
                System.out.println("invalid input only numbers");
            }
        }
        System.out.print("enter number of episodes");
        String numberOfEpisodes = scanner.nextLine();
        Seriesmodel newSeries = new Seriesmodel(seriesId,seriesName,seriesAge,numberOfEpisodes);
        seriesList.add(newSeries);
        System.out.println("\nSeries details have been saved successfully");
        System.out.println("addd:" + newSeries.toString());
    }
    public void SearchSeries(){
        System.out.println("\n====================== search Tv series=========");
        if (seriesList.isEmpty()){
            System.out.println("no series data is found");
            return;
        }
        System.out.print("Enter series Id to search");
        String searchId= scanner.nextLine();
        Seriesmodel foundSeries =null;
        for (Seriesmodel Series : seriesList){
            if (Series.SeriesID.equals(searchId)){
                foundSeries=Series;
                break;
            }
        }
        if (foundSeries!= null) {
            System.out.println("\nSeries found");
            System.out.println("=============");
            foundSeries.displayseriesInfo();
        }else{
            System.out.println("no data found");
        }

    }
    public  void updateSeries(){
        System.out.println("\n================== update Tv series ========");
        if (seriesList.isEmpty()){
            System.out.println("no series data found");
            return;
        }
        System.out.println("enter series id to update");
        String seriesId = scanner.nextLine();
        Seriesmodel seriestoUpdate = null;
        for (Seriesmodel Series : seriesList){
            if (Series.SeriesID.equals(seriesId)) {
                seriestoUpdate = Series;
                break;
            }
        }
        if (seriesId==null){
            System.out.println("no sereis data found");
            return;
        }
        System.out.println("\nCurrent sries deatails:");
        seriestoUpdate.displayseriesInfo();
        System.out.println("enter new details(press enter to keep current value");
        System.out.print("new series name" + seriestoUpdate.SeriesName);
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()){
            seriestoUpdate.SeriesName=newName;
        }
        System.out.print("new age restrictiom(2-18)[" + seriestoUpdate.SerieAge );
        String newAge = scanner.nextLine();
        if (!newAge.trim().isEmpty()){
            try {
                int age = Integer.parseInt(newAge);
                if (age >= 2 && age <= 18) {
                    seriestoUpdate.SerieAge = newAge;
                } else {
                    System.out.println("invalid age restriction keeping current value");
                }
            } catch (NumberFormatException e){
                System.out.println("invlaid input");
            }

        }
        System.out.print("new number of episodes [" + seriestoUpdate.SeriesNumberOfEpisodes+"]:");
        String newEpisodes = scanner.nextLine();
        if(!newEpisodes.trim().isEmpty()){
            seriestoUpdate.SeriesNumberOfEpisodes=newEpisodes;
        }
        System.out.println("\nseries updates successfully!");
        System.out.println("updated details");
        seriestoUpdate.displayseriesInfo();

    }
    public void DeleteSeries() {
        System.out.println("\n====== Delete Tv series=======");
        if (seriesList.isEmpty()) {
            System.out.println("no series Id to delete");
            return;
        }
        System.out.print("enter series id to delete");
        String seriesid = scanner.nextLine();
        Seriesmodel SeriestoDelete = null;
        for (Seriesmodel Series : seriesList) {
            if (Series.SeriesID.equals(seriesid)) {
                SeriestoDelete = Series;
                break;
            }

        }
        if (SeriestoDelete == null) {
            System.out.println("no series data found with this id");
            return;
        }
        System.out.println("\nSeries to be deleted");
        SeriestoDelete.displayseriesInfo();
        System.out.print("are you sure you want to delete");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            seriesList.remove(SeriestoDelete);
            System.out.println("Series deleted!");
        } else {
            System.out.println("delete cancelled");

        }
    }
    public void SeriesReport(){
        System.out.println("\n======= Series Report =========");
        System.out.println("report generated from memory collection");
        System.out.println("==============================================");
        if (seriesList.isEmpty()){
            System.out.println("no tv series has been found yet");
            return;
        }
        System.out.println("Total series in System:" + seriesList.size());
        System.out.println("\nDetailed series list");
        System.out.println("===========================================");
        for (int i = 0;i<seriesList.size();i++){
            Seriesmodel Series = seriesList.get(i);
            System.out.println("\nseries #"+ (i+1));
            System.out.println("---------------------");
            Series.displayseriesInfo();

        }


        }
        public void exitseriesApplication(){
        System.out.println("\n============ series report ==============");
        System.out.println("thank you for using TV series management ");
        System.out.println("application");
        System.out.println("===================================");
        scanner.close();
        System.exit(0);

    }
    public void displayMainMenu(){
        System.out.println("\n========== new menu=============");
        System.out.println("1, capture new tv serie");
        System.out.println("2, search new tv series");
        System.out.println("3, update new tv series");
        System.out.println("4, delete tv series");
        System.out.println("5, view series report");
        System.out.println("6, exit application");
        System.out.println("=====================================");
        System.out.println("please select a option (1-6)");
    }
    public int getMenuchoice(){
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
        }

}
