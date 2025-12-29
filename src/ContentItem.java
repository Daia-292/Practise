import java.time.LocalDate;

public abstract class ContentItem {
    private int id;
    private static int idGen = 1;
    private String title;
    protected int year;
    protected int durationMinutes;
    protected int currentyear = LocalDate.now().getYear();
    protected int age;

    public ContentItem(){
        this.id = idGen++;
    }
    public ContentItem(String title,int year, int durationMinutes){
        this();
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    public void setYear(int year) {

        if(year >= 1990 && year <= currentyear){
        this.year = year;}
    }

    public void setTitle(String title) {
        if(title != null){
        this.title = title;}
    }

    public void setDurationMinutes(int durationMinutes) {
        if(durationMinutes>0){
        this.durationMinutes = durationMinutes;}
    }
    public int getAge(){
        age = currentyear-year;
        return age;
    }

    public abstract double getLicenseCost(int currentYear);

    @Override
    public String toString(){return id + " "+title+" "+year+" "+durationMinutes+" ";}

}
