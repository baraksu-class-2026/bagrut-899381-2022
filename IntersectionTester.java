import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.junit.Test;

public class IntersectionTester {
  private Node<Integer> list(Integer... values) {
    Node<Integer> result = null;
    for (int i = values.length - 1; i >= 0; i--) {
      result = new Node<>(values[i], result);
    }
    return result;
  }

  private void assertValues(Node<Integer> result, Integer... expected) {
    Set<Integer> values = new HashSet<>();
    while (result != null) {
      assertTrue("Duplicate value in intersection", values.add(result.getValue()));
      result = result.getNext();
    }
    assertEquals(new HashSet<>(Arrays.asList(expected)), values);
  }

  /** Two empty lists have an empty intersection. */
  @Test
  public void intersection_bothListsEmpty_returnsNull() {
    assertNull(Q01.intersection(null, null));
  }

  /** An empty input makes the intersection empty. */
  @Test
  public void intersection_oneListEmpty_returnsNull() {
    assertNull(Q01.intersection(null, list(1, 2)));
    assertNull(Q01.intersection(list(1, 2), null));
  }

  /** Lists with no shared values have an empty intersection. */
  @Test
  public void intersection_disjointLists_returnsNull() {
    assertNull(Q01.intersection(list(-5, 0), list(7, 1000)));
  }

  /** Only shared values appear, without duplicates. */
  @Test
  public void intersection_overlappingLists_returnsDistinctSharedValues() {
    assertValues(Q01.intersection(list(1, 2, 2, 3), list(3, 4, 1, 1)), 1, 3);
  }

  /** Equal values match even when they are different Integer objects. */
  @Test
  public void intersection_equalValues_returnsAllDistinctValues() {
    assertValues(Q01.intersection(list(-500, 1000, -500), list(1000, -500)),
        -500, 1000);
  }
}
