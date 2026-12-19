public class Q01 {
  public static Node<Integer> createUnion(Node<Integer> lst1, Node<Integer> lst2) {
    Node<Integer> union = null;
    Node<Integer> current = lst1;
    while (current != null) {
      if (!exists(union, current.getValue())) {
        union = new Node<>(current.getValue(), union);
      }
      current = current.getNext();
    }
    current = lst2;
    while (current != null) {
      if (!exists(union, current.getValue())) {
        union = new Node<>(current.getValue(), union);
      }
      current = current.getNext();
    }
    return union;

  }
  public static boolean exists(Node<Integer> lst, Integer value) {
    while (lst != null) {
      if (lst.getValue().equals(value)) {
        return true;
      }
      lst = lst.getNext();
    }
    return false;
  }
  public static Node<Integer> intersection(Node<Integer> lst1, Node<Integer> lst2) {
    Node<Integer> intersection = null;
    Node<Integer> current = lst1;
    while (current != null) {
      if (exists(lst2, current.getValue()) && !exists(intersection, current.getValue())) {
        intersection = new Node<>(current.getValue(), intersection);
      }
      current = current.getNext();
    }
    return intersection;
  }

}
