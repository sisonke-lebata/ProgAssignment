import java.awt.geom.Area;
import java.util.*;
public class ScheduleManager {
    private ArrayList<loadshedding> schedules;
    private Scanner input;
    public ScheduleManager(){
        this.schedules=new ArrayList<>();
        this.input=new Scanner(System.in);

    }
    public void addschedules(){
        System.out.println("\n===== add new schedule===");
        System.out.print("enter schedule id: ");
        String id= input.nextLine();
        String Area=input.nextLine();
        String stage;
        do{
            System.out.print("enter stage(1-8):");
            stage= input.nextLine();
        }while (!isValidstage(stage));
        System.out.print("Enter duration(in hours)");
        String duration = input.nextLine();
        loadshedding newschedule = new loadshedding(id,stage,duration,Area);
        schedules.add(newschedule);
        System.out.println("schedule added successfully");
    }
    public void viewAllSchedules(){
        System.out.println("\n=== All Schedules === ");
        if (schedules.isEmpty()){
            System.out.println("no schedules found");
            return;
        }
        for (int i=0;i<schedules.size();i++){
            System.out.println((i+1)+ " ");
            schedules.get(i).displayInfo();
        }
    }
    public void SearchSchedule(){
        System.out.println("\n search schedule =====");
        if (schedules.isEmpty()){
            System.out.println("no schedules found");
            return;
        }
        System.out.print("enter area name to search:");
        String searchArea =input.nextLine().toLowerCase();
        boolean found = false;
        for (loadshedding schedule : schedules){
            if (schedule.areaname.toLowerCase().contains(searchArea)){
                schedule.displayInfo();
                found=true;
            }
        }
        if (!found){
            System.out.println("no schedules found for area: " + searchArea);
        }
    }
    public void GenerateReport(){
        System.out.println("\n======== loadshedding report =========");
        if (schedules.isEmpty()){
            System.out.println("no data is available for report.");
            return;
        }
        System.out.println("total schedules:" + schedules.size());
        Map<String , Integer>stagecounts = new HashMap<>();
        for (loadshedding schedule : schedules){
            stagecounts.put("stage" + schedule.stage,stagecounts.getOrDefault("stage"+ schedule.stage,0)+1);

        }
        System.out.println("\nStage distribution");
        for (Map.Entry<String,Integer> entry :stagecounts.entrySet()){
            System.out.println(entry.getKey()+ ":" + entry.getValue()+ "areas");
        }
        System.out.println("\nall schedules");
        viewAllSchedules();
    }
    public void showMenu(){
        System.out.println("\n============= load shedding menu==========");
        System.out.println("1, add schedule");
        System.out.println("2, view all schedule");
        System.out.println("3, search by area");
        System.out.println("4, generate report");
        System.out.println("5, exit");
        System.out.println("choose option");

    }
    public int getchoice(){
        try {
            return Integer.parseInt(input.nextLine());
        }catch (NumberFormatException e){
            return -1;
        }
    }
    private boolean isValidstage(String stage){
        try {
            int stageNum = Integer.parseInt(stage);
            return stageNum >= 1 && stageNum <= 8;
        }catch (NumberFormatException e){
            return false;
        }
    }
}
