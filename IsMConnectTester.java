import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class IsMConnectTester {
  private Queue<Integer> queue(Integer... values) {
    Queue<Integer> result = new Queue<>();
    for (Integer value : values) {
      result.insert(value);
    }
    return result;
  }

  private void assertConnection(boolean expected, Queue<Integer> q1, Queue<Integer> q2, int m) {
    String originalQ1 = q1.toString();
    String originalQ2 = q2.toString();
    boolean result = Q02.isMConnect(q1, q2, m);
    assertEquals("First queue must remain unchanged", originalQ1, q1.toString());
    assertEquals("Second queue must remain unchanged", originalQ2, q2.toString());
    assertEquals(expected, result);
  }

  /** A matching suffix and prefix form a connection. */
  @Test
  public void isMConnect_matchingSuffixAndPrefix_returnsTrue() {
    assertConnection(true, queue(1, 2, 3, 4), queue(3, 4, 5), 2);
  }

  /** The entire first queue can match the second queue's prefix. */
  @Test
  public void isMConnect_entireFirstQueueMatches_returnsTrue() {
    assertConnection(true, queue(1, 2, 3), queue(1, 2, 3, 4), 3);
  }

  /** A mismatch after an initial match breaks the connection. */
  @Test
  public void isMConnect_mismatchedValues_returnsFalse() {
    assertConnection(false, queue(1, 2, 3), queue(2, 4, 5), 2);
  }

  /** Zero-length connections do not change either queue. */
  @Test
  public void isMConnect_zeroLength_returnsTrue() {
    assertConnection(true, queue(1, 2), queue(3, 4), 0);
    assertConnection(true, queue(), queue(), 0);
  }

  /** Equal integer values match even when they are distinct objects. */

  @Test
  public void isMConnect_distinctIntegerObjectsWithEqualValues_returnsTrue() {
    assertConnection(true, queue(new Integer(1000)), queue(new Integer(1000)), 1);
  }
}
