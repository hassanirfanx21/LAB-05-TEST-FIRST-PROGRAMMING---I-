package tweeter;

//Muhammad Hassan Irfan (464849)
import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Extract {

    public static Timespan getTimespan(List<Tweet> tweets) {
        assert tweets != null && !tweets.isEmpty();

        Instant start = tweets.get(0).getTimestamp();
        Instant end = start;

        for (Tweet t : tweets) {
            Instant time = t.getTimestamp();
            if (time.isBefore(start))
                start = time;
            if (time.isAfter(end))
                end = time;
        }

        return new Timespan(start, end);
    }

    public static Set<String> getMentionedUsers(List<Tweet> tweets) {
        Set<String> mentioned = new HashSet<>();

        for (Tweet tweet : tweets) {
            String text = tweet.getText();
            String[] words = text.split("\\s+");
            for (String word : words) {
                if (word.startsWith("@")) {
                    String clean = word.substring(1)
                            .replaceAll("[^A-Za-z0-9_-]", "");
                    if (!clean.isEmpty()) {
                        mentioned.add(clean.toLowerCase());
                    }
                }
            }
        }

        return mentioned;
    }
}
