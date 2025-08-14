public class Seriesmodel {
    public String SeriesID;
    public String SeriesName;
    public String SerieAge;
    public String SeriesNumberOfEpisodes;
    public Seriesmodel(String seriesId,String seriesName,String seriesAge,String SeriesNumberOfepisodes){
        this.SerieAge=seriesAge;
        this.SeriesID= seriesId;
        this.SeriesName=seriesName;
        this.SeriesNumberOfEpisodes=SeriesNumberOfepisodes;
    }
    public void displayseriesInfo(){
        System.out.println("series Id"+ SeriesID);
        System.out.println("series name"+ SeriesName);
        System.out.println("series age"+ SerieAge);
        System.out.println("number of series episodes"+ SeriesNumberOfEpisodes);
    }

}

