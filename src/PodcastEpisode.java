public class PodcastEpisode extends ContentItem implements Downloadable {
    private String hostName;
    private double cost;
    private int ageFactor = 1;

    public PodcastEpisode(String title,int year, int durationMinutes,String hostName){
        super(title,year,durationMinutes);
        this.hostName = hostName;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        return cost = 0.03 * durationMinutes + ageFactor;
    }

    public void setAgeFactor(int ageFactor) {
        if(age<=2){
            ageFactor = 3;
        }
    }
    @Override
    public String toString(){return hostName;}

    @Override
    public void download(){
        System.out.println("Downloading podcast hosted by " + hostName);
    }
    @Override
    public int getMaxDownloadsPerDay() {
        return 10;
    }
}
