package tweeter;
// Muhammad Hassan Irfan

// 464849

import static org.junit.Assert.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Test;

public class FilterTest {

    /*
     * Testing Strategy:
     * 
     * writtenBy()
     * - Partition by number of matching tweets:
     * Single tweet matches
     * Multiple tweets match
     * Case  insensitive match
     * No matching tweet
     *
     * inTimespan()
     * - Partition by number of tweets inside the timespan:
     * Single tweet inside
     * Multiple tweets inside
     * No tweets inside
     *
     * containing()
     * - Partition by words in tweet text:
     * Single word match
     * Multiple words match
     * Case-insensitive match
     * No word match
     */

    // Sample timestamps
    private static final Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
    private static final Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
    private static final Instant d3 = Instant.parse("2016-02-17T12:00:00Z");

    // Sample tweets
    private static final Tweet tweet1 = new Tweet(1, "hassan", "Cricket match today", d1);
    private static final Tweet tweet2 = new Tweet(2, "irfan", "Match starts in 30 minutes #excited", d2);
    private static final Tweet tweet3 = new Tweet(3, "hassan", "I met @Irfan yesterday", d3);

    @Test(expected = AssertionError.class)
    // Ensure assertions are enabled; basic sanity check
    public void testAssertionsEnabled() {
        assert false;
    }

    //  writtenBy tests 

    @Test
    // Single tweet matches the author filterss
    public void testWrittenBy_SingleTweetMatch() {
        List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "hassan");
        assertEquals(1, result.size());
        assertTrue(result.contains(tweet1));
    }

    @Test
    // Multiple tweets match the author filters
    public void testWrittenBy_MultipleTweetsMatch() {
        List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2, tweet3), "hassan");
        assertEquals(2, result.size());
        assertTrue(result.containsAll(Arrays.asList(tweet1, tweet3)));
    }

    @Test
    // Author filter should be case-insensitives
    public void testWrittenBy_CaseInsensitiveMatch() {
        List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "HASSAN");
        assertEquals(1, result.size());
        assertTrue(result.contains(tweet1));
    }

    @Test
    // No tweet matches the given authorss
    public void testWrittenBy_NoTweetMatch() {
        List<Tweet> result = Filter.writtenBy(Arrays.asList(tweet1, tweet2), "ali");
        assertTrue(result.isEmpty());
    }

    // -------- inTimespan tests --------

    @Test
    // Single tweet falls within the timespanss
    public void testInTimespan_SingleTweetInside() {
        Timespan span = new Timespan(d1, d1);
        List<Tweet> result = Filter.inTimespan(Arrays.asList(tweet1, tweet2), span);
        assertEquals(1, result.size());
        assertTrue(result.contains(tweet1));
    }

    @Test
    // Multiple tweets fall within the timespanss
    public void testInTimespan_MultipleTweetsInside() {
        Timespan span = new Timespan(d1, d2);
        List<Tweet> result = Filter.inTimespan(Arrays.asList(tweet1, tweet2, tweet3), span);
        assertEquals(2, result.size());
        assertTrue(result.containsAll(Arrays.asList(tweet1, tweet2)));
    }

    @Test
    // No tweets fall within the timespans
    public void testInTimespan_NoTweetInside() {
        Timespan span = new Timespan(d3.plusSeconds(60), d3.plusSeconds(120));
        List<Tweet> result = Filter.inTimespan(Arrays.asList(tweet1, tweet2, tweet3), span);
        assertTrue(result.isEmpty());
    }

    // -------- containing tests --------

    @Test
    // Tweet contains a single search words
    public void testContaining_SingleWordMatch() {
        List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2, tweet3), Arrays.asList("cricket"));
        assertEquals(1, result.size());
        assertTrue(result.contains(tweet1));
    }

    @Test
    // Tweets contain at least one of multiple search wordss
    public void testContaining_MultipleWordsMatch() {
        List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2, tweet3), Arrays.asList("match", "met"));
        assertEquals(3, result.size());
        assertTrue(result.containsAll(Arrays.asList(tweet1, tweet2, tweet3)));
    }

    @Test
    // Word matching is case insensitives
    public void testContaining_CaseInsensitiveMatch() {
        List<Tweet> result = Filter.containing(Arrays.asList(tweet1), Arrays.asList("CRICKET"));
        assertEquals(1, result.size());
        assertTrue(result.contains(tweet1));
    }

    @Test
    // No tweets contain any of the search wordss
    public void testContaining_NoWordsMatch() {
        List<Tweet> result = Filter.containing(Arrays.asList(tweet1, tweet2), Arrays.asList("football"));
        assertTrue(result.isEmpty());
    }
}
