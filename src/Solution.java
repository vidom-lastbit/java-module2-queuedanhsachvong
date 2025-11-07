public class Solution {
    private Queue q;

    public Solution() {
        this.q = new Queue();
    }

    public void enQueue(int data) {
        Node newNode = new Node(data);

        if (q.front == null) {
            q.front = newNode;
            q.rear = newNode;
            q.rear.link = q.front;
        } else {
            newNode.link = q.front;
            q.rear.link = newNode;
            q.rear = newNode;
        }
    }

    public void deQueue() {
        if (q.front == null) {
            System.out.println("Hàng đợi trống, không thể xóa!");
            return;
        }

        Node temp = q.front;
        if (q.front == q.rear) {
            q.front = null;
            q.rear = null;
        } else {
            q.front = q.front.link;
            q.rear.link = q.front;
        }
        System.out.println("\nĐã xóa phần tử: " + temp.data);
    }

    public void displayQueue() {
        if (q.front == null) {
            System.out.println("Hàng đợi trống.");
            return;
        }

        Node temp = q.front;
        System.out.print("Các phần tử trong hàng đợi: ");
        do {
            System.out.print(temp.data + " ");
            temp = temp.link;
        } while (temp != q.front);

        System.out.println();
        System.out.println("-> Front: " + q.front.data);
        System.out.println("-> Rear: " + q.rear.data);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println("--- enQueue(14) ---");
        solution.enQueue(14);
        solution.displayQueue();

        System.out.println("\n--- enQueue(22) ---");
        solution.enQueue(22);
        solution.displayQueue();

        System.out.println("\n--- enQueue(-6) ---");
        solution.enQueue(-6);
        solution.displayQueue();

        solution.deQueue();
        solution.displayQueue();

        solution.deQueue();
        solution.displayQueue();
        
        System.out.println("\n--- enQueue(9) ---");
        solution.enQueue(9);
        solution.displayQueue();

        System.out.println("\n--- enQueue(20) ---");
        solution.enQueue(20);
        solution.displayQueue();
        
        solution.deQueue();
        solution.displayQueue();
        
        solution.deQueue();
        solution.displayQueue();
        
        solution.deQueue();
        solution.displayQueue();
    }
}