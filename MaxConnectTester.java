import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MaxConnectTester {
  private Queue<Integer> queue(Integer... values) {
    Queue<Integer> result = new Queue<>();
    for (Integer value : values) {
      result.insert(value);
    }
    return result;
  }

  private void assertMaximum(int expected, Queue<Integer> q1, Queue<Integer> q2) {
    String originalQ1 = q1.toString();
    String originalQ2 = q2.toString();
    int result = Q02.maxConnect(q1, q2);
    assertEquals("First queue must remain unchanged", originalQ1, q1.toString());
    assertEquals("Second queue must remain unchanged", originalQ2, q2.toString());
    assertEquals(expected, result);
  }

  /** The largest matching suffix and prefix determines the result. */
  @Test
  public void maxConnect_partialOverlap_returnsOverlapLength() {
    assertMaximum(2, queue(1, 2, 3, 4), queue(3, 4, 5));
  }

  /** The shorter queue can be completely connected. */
  @Test
  public void maxConnect_fullOverlap_returnsShorterQueueLength() {
    assertMaximum(3, queue(1, 2, 3), queue(1, 2, 3, 4));
  }

  /** Multiple possible connections select the longest one. */
  @Test
  public void maxConnect_multipleOverlaps_returnsLargest() {
    assertMaximum(3, queue(7, 1, 1, 1), queue(1, 1, 1, 2));
  }

  /** No matching suffix and prefix gives zero. */
  @Test
  public void maxConnect_noOverlap_returnsZero() {
    assertMaximum(0, queue(1, 2, 3), queue(1, 4));
  }

  /** An empty input has no positive-length connection. */
  @Test
  public void maxConnect_emptyQueue_returnsZero() {
    assertMaximum(0, queue(), queue(1, 2));
    assertMaximum(0, queue(1, 2), queue());
    assertMaximum(0, queue(), queue());
  }

  /** Connections longer than ten are supported too. */
  @Test
  public void maxConnect_longOverlap_returnsOverlapLength() {
    assertMaximum(12, queue(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12),
        queue(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13));
  }
}
