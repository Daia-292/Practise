public class VideoLecture extends ContentItem implements Downloadable{
    private String quality;
    protected double cost;
    private int ageFactor = 2;

    public VideoLecture(String title,int year, int durationMinutes,String quality){
        super(title,year,durationMinutes);
        this.quality = quality;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        return cost = 0.05 * durationMinutes + ageFactor;
    }

    public void setAgeFactor(int ageFactor) {
        if(age<=2){
            ageFactor = 5;
        }
    }
    @Override
    public String toString(){return quality;}

    @Override
    public void download(){
        System.out.println("Downloading video in " + quality + "...");
    }
    @Override
    public int getMaxDownloadsPerDay() {
        return 3;
    }

}
