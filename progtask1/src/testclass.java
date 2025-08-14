public class testclass {
    private  static int testpassed =0;
    private static int tesstTotal;
    public static void TestSeriesModel() {
        System.out.println("\n--- testing series");
        Seriesmodel series1 = new Seriesmodel("s001", "Breaking bad", "15", "63");
        if (series1.SeriesID.equals("s001") &&
                series1.SeriesName.equals("breaking bad") &&
                series1.SerieAge.equals("16") &&
                series1.SeriesNumberOfEpisodes.equals("61")) {
            System.out.println("test1 passed");
            testpassed++;
        } else {
            System.out.println("test1 failed");
        }
        Seriesmodel series2 = new Seriesmodel();
        if (series1.SeriesID.equals("") &&
                series1.SeriesName.equals("") &&
                series1.SerieAge.equals("") &&
                series1.SeriesNumberOfEpisodes.equals("")) {
            System.out.println("test2 passed");
            testpassed++;
        } else {
            System.out.println("test failed");
        }
        tesstTotal++;
        series2.SeriesID = "s002";
        series2.SeriesName = "stranger things";
        series2.SerieAge = "14";
        series2.SeriesNumberOfEpisodes = "34";
        if (series2.SeriesID.equals("s002") &&
                series2.SeriesName.equals("stranger things") &&
                series1.SerieAge.equals("14") &&
                series1.SeriesNumberOfEpisodes.equals("34")) {
            System.out.println("test3 passed");
            testpassed++;
        } else {
            System.out.println("test3 failed");


        }
    }
    public static void TestSeriesfunction(){
        System.out.println("\n--- testing series clss");
        try {
            Series seriesManager = new Series();
            if (seriesManager != null) {
                System.out.println("test 5 passed");
                testpassed++;
            } else {
                System.out.println("test 5 passed");
            }
        }catch (Exception e){
            tesstTotal++;
            System.out.println("test 5 failed");
        }
        try {

        }

    }
    private static boolean isAgevalid(String age){
        try {
            int AgeNum = Integer.parseInt(age);
            return AgeNum >= 2 && AgeNum <= 18;
        }catch (NumberFormatException e){
            return false;
        }
    }

}
