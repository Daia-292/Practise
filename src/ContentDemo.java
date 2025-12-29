import java.time.LocalDate;
import java.util.ArrayList;

public class ContentDemo {
    static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();
        items.add(new VideoLecture("Figma prototyping", 2023, 30, "4K"));
        items.add(new VideoLecture("Java for beginners", 2025, 10, "HD"));
        int currentYear = LocalDate.now().getYear();

        for (ContentItem item : items) {
            System.out.println(item.toString()
                    + " | licenseCost=" + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable downloadable = (Downloadable) item;
                downloadable.download();
                System.out.println("Max downloads : " + downloadable.getMaxDownloadsPerDay());
            }
        }
    }
}