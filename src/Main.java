import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

// מחלקות עזר עבור הצמתים
class Node {
    int data;
    Node next;
    public Node(int data) { this.data = data; }
}

class DNode {
    int data;
    DNode next, prev;
    public DNode(int data) { this.data = data; }
}

class MatrixNode {
    int row, col, val;
    MatrixNode right, down;
    public MatrixNode(int row, int col, int val) {
        this.row = row; this.col = col; this.val = val;
    }
}

// מחלקה עבור שאלה 3 (מחסנית משני תורים)
class MyStack {
    private Queue<Integer> q1 = new LinkedList<>();
    private Queue<Integer> q2 = new LinkedList<>();

    public void push(int x) {
        q2.add(x);
        while (!q1.isEmpty()) {
            q2.add(q1.poll());
        }
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public int pop() {
        if (q1.isEmpty()) throw new RuntimeException("Stack is empty");
        return q1.poll();
    }

    public int top() {
        if (q1.isEmpty()) throw new RuntimeException("Stack is empty");
        return q1.peek();
    }
}

public class Main {

    // שאלה 1
    public static Node mergeLists(Node head1, DNode head2, int x) {
        Node dummy = new Node(0);
        Node tail = dummy;

        while (head1 != null && head2 != null) {
            if (head1.data == x) { head1 = head1.next; continue; }
            if (head2.data == x) { head2 = head2.next; continue; }

            if (head1.data <= head2.data) {
                tail.next = new Node(head1.data);
                head1 = head1.next;
            } else {
                tail.next = new Node(head2.data);
                head2 = head2.next;
            }
            tail = tail.next;
        }

        while (head1 != null) {
            if (head1.data != x) {
                tail.next = new Node(head1.data);
                tail = tail.next;
            }
            head1 = head1.next;
        }

        while (head2 != null) {
            if (head2.data != x) {
                tail.next = new Node(head2.data);
                tail = tail.next;
            }
            head2 = head2.next;
        }

        return dummy.next;
    }

    // שאלה 2
    public static void Insert(MatrixNode[] A, MatrixNode[] B, int i, int j, int k) {
        MatrixNode newNode = new MatrixNode(i, j, k);

        MatrixNode rowHead = A[i];
        if (rowHead == null || rowHead.col > j) {
            newNode.right = rowHead;
            A[i] = newNode;
        } else {
            MatrixNode curr = rowHead;
            while (curr.right != null && curr.right.col < j) {
                curr = curr.right;
            }
            newNode.right = curr.right;
            curr.right = newNode;
        }

        MatrixNode colHead = B[j];
        if (colHead == null || colHead.row > i) {
            newNode.down = colHead;
            B[j] = newNode;
        } else {
            MatrixNode curr = colHead;
            while (curr.down != null && curr.down.row < i) {
                curr = curr.down;
            }
            newNode.down = curr.down;
            curr.down = newNode;
        }
    }

    // שאלה 4
    public static Stack<Integer> sortStack(Stack<Integer> stack) {
        Stack<Integer> tempStack = new Stack<>();
        while (!stack.isEmpty()) {
            int current = stack.pop();
            while (!tempStack.isEmpty() && tempStack.peek() > current) {
                stack.push(tempStack.pop());
            }
            tempStack.push(current);
        }
        return tempStack;
    }

    // שאלה 5
    public static String compareAandB(String str) {
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            if (c != 'a' && c != 'b') continue;
            if (stack.isEmpty()) {
                stack.push(c);
            } else {
                if (stack.peek() != c) stack.pop();
                else stack.push(c);
            }
        }
        if (stack.isEmpty()) return "a and b appear equal times";
        else return stack.peek() == 'a' ? "a appears more" : "b appears more";
    }

    // שאלה 6
    public static void splitList(Node head, Stack<Integer> stack, Queue<Integer> queue) {
        Node current = head;
        while (current != null) {
            if (current.data % 2 == 0) stack.push(current.data);
            else queue.add(current.data);
            current = current.next;
        }
    }

    // שאלה 7
    public static boolean compareSumsAndClean(DNode listHead, Stack<Integer> stack) {
        long listSum = 0;
        DNode current = listHead;
        while (current != null) {
            DNode nextNode = current.next;
            if (current.data > 1001) {
                if (current.prev != null) current.prev.next = current.next;
                if (current.next != null) current.next.prev = current.prev;
            } else {
                listSum += current.data;
            }
            current = nextNode;
        }

        long stackSum = 0;
        Stack<Integer> tempStack = new Stack<>();
        while (!stack.isEmpty()) {
            int val = stack.pop();
            if (val <= 1001) {
                stackSum += val;
                tempStack.push(val);
            }
        }
        while (!tempStack.isEmpty()) stack.push(tempStack.pop());

        return listSum > stackSum;
    }

    // כאן אפשר לבדוק את הקוד
    public static void main(String[] args) {
        System.out.println("הפרויקט מוכן! הפעלת הפונקציות מתבצעת מכאן.");
    }
}