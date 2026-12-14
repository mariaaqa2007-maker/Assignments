
package assignment_1;

public class Main {

    // تعريف العقدة (Node) الخاصة بالقائمة المترابطة
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // تعريف القائمة المترابطة ودوالها
    static class SinglyLinkedList {
        Node head;

        // دالة مساعدة لإضافة عناصر في نهاية القائمة للتجربة

        public void append(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        // دالة مساعدة لطباعة القائمة
        public void display() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }

            System.out.println("null");
        }

        // =====================================================================
        // Question 5 (Odd): Write a function to concatenate two linked lists
        // =====================================================================
        public static Node concatenate(Node head1, Node head2) {
            if (head1 == null) return head2;
            if (head2 == null) return head1;

            Node current = head1;
            while (current.next != null) {
                current = current.next;
            }
            current.next = head2;

            return head1;
        }

        // =====================================================================
        // Question 6 (Even): Write a function to rotate a linked list to the
        // right by k places, where k is a non-negative integer
        // =====================================================================
        public void rotateRight(int k) {
            if (head == null || head.next == null || k == 0) return;

            // 1. حساب طول القائمة والوصول لآخر عقدة
            Node tail = head;
            int length = 1;
            while (tail.next != null) {

                tail = tail.next;
                length++;
            }

            // 2. تقليل عدد الدورات إذا كانت k أكبر من طول القائمة
            k = k % length;
            if (k == 0) return;

            // 3. ربط النهاية بالبداية لتصبح قائمة دائرية مؤقتاً
            tail.next = head;

            // 4. التحرك بمقدار (length - k) للوصول للنهاية الجديدة
            int stepsToNewTail = length - k;
            Node newTail = head;
            for (int i = 1; i < stepsToNewTail; i++) {
                newTail = newTail.next;
            }


            // 5. تحديث الرأس الجديد وفصل الحلقة
            head = newTail.next;
            newTail.next = null;
        }

        // =====================================================================
        // Question 7 (Odd): Write a function to search for element in singly
        // linked list and return its position (1-based position)
        // =====================================================================
        public int searchPosition(int key) {
            Node current = head;
            int position = 1; // الترقيم يبدأ من 1 (الموقع الأول)

            while (current != null) {
                if (current.data == key) {
                    return position;
                }
                current = current.next;
                position++;
            }
            return -1; // العنصر غير موجود
        }

        // =====================================================================
        // Question 8 (Even): Write a function to find the index of a given data
        // value in a linked list. If not found, return -1 (0-based index)
        // =====================================================================
        public int findIndex(int value) {

            Node current = head;
            int index = 0; // الفهرس (Index) يبدأ من 0

            while (current != null) {
                if (current.data == value) {
                    return index;
                }
                current = current.next;
                index++;
            }
            return -1; // القيمة غير موجودة
        }

        // =====================================================================
        // Question 9 (Odd): Write a function to remove at specific position
        // from singly linked list (0-based position)

        // =====================================================================
        public void removeAtPosition(int position) {
            if (head == null || position < 0) {
                System.out.println("Invalid position or empty list.");
                return;
            }

            // إذا كان الحذف لأول عنصر (الموقع 0)
            if (position == 0) {
                head = head.next;
                return;
            }

            Node current = head;
            // الوصول للعقدة التي تسبق الموقع المطلوب حذفه
            for (int i = 0; current != null && i <

                    position - 1; i++) {
                current = current.next;
            }

            // التحقق من أن الموقع ضمن حدود القائمة
            if (current == null || current.next == null) {
                System.out.println("Position out of bounds.");
                return;
            }

            // تجاوز العقدة المطلوب حذفها
            current.next = current.next.next;
        }
    }

    // =========================================================================

    // الدالة الرئيسية لاختبار جميع الدوال والتأكد من عملها بدون أخطاء
    // =========================================================================
    public static void main(String[] args) {
        // --- اختبار السؤال 5 (دمج قائمتين) ---
        System.out.println("--- Question 5: Concatenate ---");
        SinglyLinkedList list1 = new SinglyLinkedList();
        list1.append(10);
        list1.append(20);

        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.append(30);
        list2.append(40);

        list1.head =

                SinglyLinkedList.concatenate(list1.head, list2.head);
        list1.display(); // الناتج: 10 -> 20 -> 30 -> 40 -> null

        // --- اختبار السؤال 6 (تدوير القائمة لليمين) ---
        System.out.println("\n--- Question 6: Rotate Right by k=2 ---");
        list1.rotateRight(2);
        list1.display(); // الناتج: 30 -> 40 -> 10 -> 20 -> null

        // --- اختبار السؤال 7 (البحث وإرجاع الموقع Position) ---
        System.out.println("\n--- Question 7: Search Position of 40 ---");
        System.out.println("Position: " + list1.searchPosition(40)); // الناتج: 2

        // --- اختبار السؤال 8 (البحث وإرجاع الفهرس Index) ---

        System.out.println("\n--- Question 8: Find Index of 10 ---");
        System.out.println("Index: " + list1.findIndex(10)); // الناتج: 2
        System.out.println("Index of 99 (not found): " + list1.findIndex(99)); // الناتج: -1

        // --- اختبار السؤال 9 (الحذف من موقع محدد) ---
        System.out.println("\n--- Question 9: Remove at position 1 ---");
        list1.removeAtPosition(1); // حذف العنصر في الموقع 1 (وهو 40)
        list1.display(); // الناتج: 30 -> 10 -> 20 -> null
    }
}
