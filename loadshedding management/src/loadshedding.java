public class loadshedding {
    public String scheduleid;
    public String areaname;
    public String stage ;
    public String duration;
    public loadshedding(String scheduleid, String areaName,String stage,String duration){
        this.scheduleid=scheduleid;
        this.areaname=areaName;
        this.stage=stage;
        this.duration= duration;
    }
    public void displayInfo(){
        System.out.println("ID"+ scheduleid+"area" +areaname + "stage" + stage +"duration" + duration);

    }

    }
