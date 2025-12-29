import java.time.LocalDate;
import java.util.ArrayList;

public class ContentDemo {
    static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();
        items.add(new VideoLecture("Figma prototyping", 2023, 30, "4K"));
        items.add(new VideoLecture("Java for beginners", 2025, 10, "HD"));

        items.add(new PodcastEpisode("Why global warming happening?",2011,14,"Ecofriend"));
        items.add(new PodcastEpisode("Phenomenon of memes",2024,27,"JustMax"));

        int currentYear = LocalDate.now().getYear();

        for (ContentItem item : items) {
            System.out.println(item.toString()
                    + "licenseCost=" + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable downloadable = (Downloadable) item;
                downloadable.download();
                System.out.println("Max downloads: " + downloadable.getMaxDownloadsPerDay());
            }
        }
    }
}