package tweeter;
// Muhammad Hassan Irfan

// 464849

import static org.junit.Assert.*;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import org.junit.Test;

public class ExtractTest {

    /*
     * Testing Strategy:
     * 
     * getTimespan():
     * - Partition by number of tweets in input:
     * Single tweet
     * Two tweets in chronological order
     * Two tweets in reverse order
     * Multiple tweets mixed
     * 
     * getMentionedUsers():
     * - Partition by tweet content:
     * No mentions
     * Single valid mention
     * Multiple valid mentions
     * Case-insensitive mentions
     * Invalid mentions (emails)
     */

    // Sample timestamps
    private static final Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
    private static final Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
    private static final Instant d3 = Instant.parse("2016-02-17T12:00:00Z");

    // Sample tweets
    private static final Tweet tweet1 = new Tweet(1, "hassan", "Is it okay to talk about cricket this much?", d1);
    private static final Tweet tweet2 = new Tweet(2, "irfan", "Match starts in 30 minutes #excited", d2);
    private static final Tweet tweet3 = new Tweet(3, "ahmed", "I met @Hassan yesterday", d3);
    private static final Tweet tweet4 = new Tweet(4, "fatima", "Hello @Ali and @Sara!", d1);
    private static final Tweet tweet5 = new Tweet(5, "usman", "Contact me at test@pucit.edu.pk", d2);

    @Test(expected = AssertionError.class)
    // Ensure assertions are enabled for tests
    public void testAssertionsEnabled() {
        assert false;
    }

    // -------- getTimespan tests --------

    @Test
    // Single tweet should return start and end as the same timestampss
    public void testTimespan_OneTweet() {
        Timespan ts = Extract.getTimespan(Collections.singletonList(tweet1));
        assertEquals(d1, ts.getStart());
        assertEquals(d1, ts.getEnd());
    }

    @Test
    // Two tweets in chronological orderss
    public void testTimespan_TwoTweetsOrdered() {
        Timespan ts = Extract.getTimespan(Arrays.asList(tweet1, tweet2));
        assertEquals(d1, ts.getStart());
        assertEquals(d2, ts.getEnd());
    }

    @Test
    // Two tweets in reverse order should still return correct start and end
    public void testTimespan_TwoTweetsReversed() {
        Timespan ts = Extract.getTimespan(Arrays.asList(tweet2, tweet1));
        assertEquals(d1, ts.getStart());
        assertEquals(d2, ts.getEnd());
    }

    @Test
    // Multiple tweets should return earliest start and latest endss
    public void testTimespan_MultipleTweets() {
        Timespan ts = Extract.getTimespan(Arrays.asList(tweet1, tweet2, tweet3));
        assertEquals(d1, ts.getStart());
        assertEquals(d3, ts.getEnd());
    }

    // getMentionedUsers tests -

    @Test
    // Tweet with no mentions should return empty setss
    public void testMentioned_None() {
        Set<String> users = Extract.getMentionedUsers(Arrays.asList(tweet1));
        assertTrue(users.isEmpty());
    }

    @Test
    // Single valid mention should be extracted
    public void testMentioned_Single() {
        Set<String> users = Extract.getMentionedUsers(Arrays.asList(tweet3));
        assertEquals(1, users.size());
        assertTrue(users.contains("hassan"));
    }

    @Test
    // Multiple valid mentions should all be extractedss
    public void testMentioned_Multiple() {
        Set<String> users = Extract.getMentionedUsers(Arrays.asList(tweet4));
        assertEquals(2, users.size());
        assertTrue(users.contains("ali"));
        assertTrue(users.contains("sara"));
    }

    @Test
    // Mentions should be case-insensitivess
    public void testMentioned_CaseInsensitive() {
        Tweet t = new Tweet(6, "zoe", "Hello @Alice and @ALICE", d1);
        Set<String> users = Extract.getMentionedUsers(Arrays.asList(t));
        assertEquals(1, users.size());
        assertTrue(users.contains("alice"));
    }

    @Test
    // Email addresses should not be treated as mentionss
    public void testMentioned_EmailIgnored() {
        Set<String> users = Extract.getMentionedUsers(Arrays.asList(tweet5));
        assertTrue(users.isEmpty());
    }
}
