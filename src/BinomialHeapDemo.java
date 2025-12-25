class BinomialHeapNode {
    int key;
    int degree;
    BinomialHeapNode parent;
    BinomialHeapNode child;
    BinomialHeapNode sibling;

    public BinomialHeapNode(int key) {
        this.key = key;
        this.degree = 0;
    }

    public void print(String indent) {
        System.out.println(indent + key);
        if (child != null) child.print(indent + "  ");
        if (sibling != null) sibling.print(indent);
    }
}

class BinomialHeap {
    BinomialHeapNode head;

    public void insert(int key) {
        BinomialHeap tempHeap = new BinomialHeap();
        tempHeap.head = new BinomialHeapNode(key);
        this.head = merge(this, tempHeap);
    }

    public int extractMin() {
        if (head == null) return -1;

        BinomialHeapNode minNode = head;
        BinomialHeapNode minPrev = null;
        BinomialHeapNode prev = null;
        BinomialHeapNode curr = head;

        int min = curr.key;

        while (curr != null) {
            if (curr.key < min) {
                min = curr.key;
                minPrev = prev;
                minNode = curr;
            }
            prev = curr;
            curr = curr.sibling;
        }

        if (minPrev != null) minPrev.sibling = minNode.sibling;
        else head = minNode.sibling;

        BinomialHeapNode child = reverse(minNode.child);
        BinomialHeap tempHeap = new BinomialHeap();
        tempHeap.head = child;
        head = merge(this, tempHeap);

        return min;
    }

    private BinomialHeapNode reverse(BinomialHeapNode node) {
        BinomialHeapNode prev = null;
        while (node != null) {
            BinomialHeapNode next = node.sibling;
            node.sibling = prev;
            node.parent = null;
            prev = node;
            node = next;
        }
        return prev;
    }

    private BinomialHeapNode merge(BinomialHeap h1, BinomialHeap h2) {
        BinomialHeapNode newHead = mergeRootLists(h1.head, h2.head);
        if (newHead == null) return null;

        BinomialHeapNode prev = null;
        BinomialHeapNode curr = newHead;
        BinomialHeapNode next = curr.sibling;

        while (next != null) {
            if ((curr.degree != next.degree) ||
                    (next.sibling != null && next.sibling.degree == curr.degree)) {
                prev = curr;
                curr = next;
            } else {
                if (curr.key <= next.key) {
                    curr.sibling = next.sibling;
                    link(next, curr);
                } else {
                    if (prev == null) newHead = next;
                    else prev.sibling = next;
                    link(curr, next);
                    curr = next;
                }
            }
            next = curr.sibling;
        }

        return newHead;
    }

    private BinomialHeapNode mergeRootLists(BinomialHeapNode h1, BinomialHeapNode h2) {
        if (h1 == null) return h2;
        if (h2 == null) return h1;

        BinomialHeapNode head;
        BinomialHeapNode tail;

        if (h1.degree <= h2.degree) {
            head = h1;
            h1 = h1.sibling;
        } else {
            head = h2;
            h2 = h2.sibling;
        }

        tail = head;

        while (h1 != null && h2 != null) {
            if (h1.degree <= h2.degree) {
                tail.sibling = h1;
                h1 = h1.sibling;
            } else {
                tail.sibling = h2;
                h2 = h2.sibling;
            }
            tail = tail.sibling;
        }

        tail.sibling = (h1 != null) ? h1 : h2;
        return head;
    }

    private void link(BinomialHeapNode y, BinomialHeapNode z) {
        y.parent = z;
        y.sibling = z.child;
        z.child = y;
        z.degree++;
    }

    public void printHeap() {
        System.out.println("Heap:");
        if (head != null)
            head.print("  ");
        else
            System.out.println("  (empty)");
        System.out.println();
    }
}

public class BinomialHeapDemo {

    public static void main(String[] args) {
        BinomialHeap heap = new BinomialHeap();

        int[] insertions = {1, 10, 4, 15, 5, 8, 3, 2, 14, 9, 7};
        System.out.println("=== INSERTIONS ===");
        for (int i = 0; i < insertions.length; i++) {
            System.out.println("Insert(" + insertions[i] + ")");
            heap.insert(insertions[i]);
            heap.printHeap();
        }

        System.out.println("=== EXTRACTIONS ===");
        for (int i = 1; i <= 4; i++) {
            int min = heap.extractMin();
            System.out.println("ExtractMin() → " + min);
            heap.printHeap();
        }
    }
}
