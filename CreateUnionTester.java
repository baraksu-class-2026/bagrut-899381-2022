import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.junit.Test;

public class CreateUnionTester {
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
      assertTrue("Duplicate value in union", values.add(result.getValue()));
      result = result.getNext();
    }
    assertEquals(new HashSet<>(Arrays.asList(expected)), values);
  }

  /** Two empty lists have an empty union. */
  @Test
  public void createUnion_bothListsEmpty_returnsNull() {
    assertNull(Q01.createUnion(null, null));
  }

  /** Either input can be empty. */
  @Test
  public void createUnion_oneListEmpty_returnsDistinctValues() {
    assertValues(Q01.createUnion(null, list(1, 2, 1)), 1, 2);
    assertValues(Q01.createUnion(list(1, 2, 1), null), 1, 2);
  }

  /** Disjoint inputs contribute all their values. */
  @Test
  public void createUnion_disjointLists_returnsAllValues() {
    assertValues(Q01.createUnion(list(-5, 0), list(7, 1000)), -5, 0, 7, 1000);
  }

  /** Repeated and shared values appear only once. */
  @Test
  public void createUnion_overlappingLists_returnsDistinctValues() {
    assertValues(Q01.createUnion(list(1, 2, 2, 3), list(3, 4, 1, 4)), 1, 2, 3, 4);
  }
}
