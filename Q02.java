public class Q02 {

  public static <T> int size(Queue<T> queue) {
    int count = 0;
    Queue<T> tempQ = new Queue<T>();
    while (!queue.isEmpty()) {
      tempQ.insert(queue.remove());
      count++;
    }
    while (!tempQ.isEmpty()) {
      queue.insert(tempQ.remove());
    }
    return count;
  }

  public static <T> void moveNItems(Queue<T> source, Queue<T> destination, int n) {
    for (int i = 0; i < n && !source.isEmpty(); i++) {
      destination.insert(source.remove());
    }
  }

  public static <T> void addAll(Queue<T> source, Queue<T> destination) {
    while (!source.isEmpty()) {
      destination.insert(source.remove());
    }
  }

  public static boolean isMConnect(Queue<Integer> q1, Queue<Integer> q2, int M) {
    Queue<Integer> temp01 = new Queue<Integer>();
    Queue<Integer> temp02 = new Queue<Integer>();

    int size1 = size(q1);

    moveNItems(q1, temp01, size1 - M);

    boolean isConnected = true;

    while (!q1.isEmpty() && isConnected) {
      if (!q1.head().equals(q2.head())) {
        isConnected = false;
      }
      temp01.insert(q1.remove());
      temp02.insert(q2.remove());
    }
    addAll(q1, temp01);
    addAll(q2, temp02);
    addAll(temp01, q1);
    addAll(temp02, q2);

    return isConnected;
  }

  public static int maxConnect(Queue<Integer> q1, Queue<Integer> q2) {
    int max = 0;
    int size1 = size(q1);
    int size2 = size(q2);
    int minSize = Math.min(size1, size2);

    for (int M = minSize; M >= 1; M--) {
      if (isMConnect(q1, q2, M)) {
        return M;
      }
    }
    return 0;
  }
}

