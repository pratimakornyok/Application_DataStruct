package com.example.mobileapplication_teachingmedia_project;

import java.util.HashMap;

public class LessonData {
    public static final HashMap<Integer, String[]> lessonData = new HashMap<>();
    static {
        // บทที่ 1
        lessonData.put(0, new String[]{
                "บทที่ 1: Data Structure คืออะไร ?<br>" + "<font color='#6650A2'>━━━━━━━━━━━━━━━</font><br>",
                "<span style='color:BLACK'>Data Structure (โครงสร้างข้อมูล) คือ <br>"
                        + "วิธีการจัดเก็บและจัดระเบียบข้อมูลในคอมพิวเตอร์เพื่อให้สามารถเข้าถึงและจัดการข้อมูลได้อย่างมีประสิทธิภาพ " +
                        "โครงสร้างข้อมูลสามารถแบ่งเป็นประเภทต่าง ๆ ที่เหมาะสมกับลักษณะการใช้งานที่แตกต่างกัน " +
                        "เช่น Stack, Queue, Linked List และ Tree ซึ่งเป็นหัวข้อสำคัญในการเรียนรู้ Data Structure ในการพัฒนาระบบที่มีประสิทธิภาพ<br>" +
                        "การเลือกใช้ Data Structure ที่เหมาะสมจะช่วยให้โปรแกรมทำงานได้เร็วขึ้น ใช้ทรัพยากรระบบน้อยลง และสามารถจัดการกับข้อมูลได้อย่างมีระเบียบ<br>" +
                        "<br>" +
                        "การเลือกโครงสร้างข้อมูลที่เหมาะสมเป็นสิ่งสำคัญในการพัฒนาโปรแกรม เพราะแต่ละประเภทของโครงสร้างข้อมูลจะมีคุณสมบัติที่เหมาะสมกับการจัดการข้อมูลในลักษณะต่าง ๆ<br> " +
                        "ตัวอย่างเช่น:<br>" +
                        "◾\uFE0F Stack <br>" +
                        "◾\uFE0F Queue<br>" +
                        "◾\uFE0F Linked List <br>" +
                        "◾\uFE0F Tree </span>"
        });
        // บทที่ 2
        lessonData.put(1, new String[]{
                "บทที่ 2: Stack<br>" + "<font color='#6650A2'>━━━━━━━━━━━━━━━</font><br>",
                "<span style='color:BLACK'>Stack เป็นโครงสร้างข้อมูลที่ทำงานตามหลักการ Last In, First Out (LIFO) " +
                        "หมายความว่า ข้อมูลที่ถูกใส่เข้ามาล่าสุดจะถูกนำออกก่อน ตัวอย่างเช่น การซ้อนของจานในร้านอาหาร จานที่วางบนสุดจะถูกหยิบออกก่อน</span><br>" +
                        "<br>" +
                        "<span style='color:BLACK'>คุณสมบัติหลัก:<br>" +
                        "◾\uFE0F Push → การเพิ่มข้อมูลเข้าไปใน Stack<br>" +
                        "◾\uFE0F Pop → การนำข้อมูลออกจาก Stack<br>" +
                        "◾\uFE0F Peek → การดูข้อมูลที่อยู่ด้านบนสุดของ Stack โดยไม่เอาออก<br>" +
                        "◾\uFE0F isEmpty → การตรวจสอบว่า Stack ว่างหรือไม่</span><br>" +
                        "<h1><span style='color:Black'>ตัวอย่าง Code </span></h1>" +
                        "<br>" +
                        "<span style='color:#228B22'>stack = []<br>" +
                        "<br>" +
                        "stack.append('A')<br>" +
                        "stack.append('B')<br>" +
                        "stack.append('C')<br>" +
                        "<br>" +
                        "printf(\"Stack หลังจากเพิ่มข้อมูล :\", stack)<br>" +
                        "<br>" +
                        "top_element = stack.pop()<br>" +
                        "printf(\"Pop ข้อมูลออกจาก Stack :\", top_element)<br>" +
                        "printf(\"Stack หลังจาก Pop :\", stack)<br></span>" +
                        "<br>" +
                        "<h2><span style='color:Black'>Output</span></h2><br>" +
                        "<span style='color:#6A5ACD';>Stack หลังจากเพิ่มข้อมูล : ['A', 'B', 'C']<br>" +
                        "Pop ข้อมูลออกจาก Stack : C <br>" +
                        "Stack หลังจาก Pop : ['A', 'B']</span>"
        });
        // บทที่ 3
        lessonData.put(2, new String[] {
                "บทที่ 3: Queue<br>" + "<font color='#6650A2'>━━━━━━━━━━━━━━━</font><br>",

                "<span style='color:BLACK'>Queue เป็นโครงสร้างข้อมูลที่ทำงานตามหลักการ First In, First Out (FIFO) " +
                        "หมายความว่า ข้อมูลที่ถูกใส่เข้ามาก่อนจะถูกนำออกก่อน เช่น คิวของลูกค้าในร้านอาหารที่มาถึงก่อนจะได้รับบริการก่อน</span><br>" +
                        "<span style='color:BLACK'>คุณสมบัติหลัก:<br>" +
                        "◾\uFE0F Enqueue → การเพิ่มข้อมูลเข้าไปใน Queue<br>" +
                        "◾\uFE0F Dequeue → การนำข้อมูลออกจาก Queue<br>" +
                        "◾\uFE0F Front → การดูข้อมูลที่อยู่ด้านหน้าโดยไม่เอาออก<br>" +
                        "◾\uFE0F isEmpty → การตรวจสอบว่า Queue ว่างหรือไม่</span><br>" +
                        "<h1><span style='color:Black'>ตัวอย่าง Code </span></h1>" +
                        "<br>" +
                        "<span style='color:#228B22'>from collections import deque<br>" +
                        "queue = deque()<br>" +
                        "<br>" +
                        "queue.append('X')<br>" +
                        "queue.append('Y')<br>" +
                        "queue.append('Z')<br>" +
                        "<br>" +
                        "printf(\"Queue หลังจากเพิ่มข้อมูล :\", list(queue))<br>" +
                        "<br>" +
                        "front_element = queue.popleft()<br>" +
                        "printf(\"Dequeue ข้อมูลออกจาก Queue :\", front_element)<br>" +
                        "printf(\"Queue หลังจาก Dequeue :\", list(queue))</span><br>"+
                        "<h2><span style='color:Black'>Output</span></h2><br>" +
                        "<span style='color:#6A5ACD';>Queue หลังจากเพิ่มข้อมูล : ['X', 'Y', 'Z']<br>" +
                        "Dequeue ข้อมูลออกจาก Queue : X <br>" +
                        "Queue หลังจาก Dequeue : ['Y', 'Z']</span>"
        });
        // บทที่ 4
        lessonData.put(3, new String[]{
                "บทที่ 4: Link-List<br>" + "<font color='#6650A2'>━━━━━━━━━━━━━━━</font><br>",
                "<span style='color:BLACK'>Linked List เป็นโครงสร้างข้อมูลที่ประกอบด้วย โหนด (Node)<br>" +
                        "โดยแต่ละโหนดจะมีข้อมูล (Data) และตัวชี้ (Pointer) ไปยังโหนดถัดไป ลิงค์ลิสต์ไม่เหมือน Array ที่มีขนาดคงที่<br>" +
                        "ทำให้มีความยืดหยุ่นสูงในการเพิ่มหรือลบข้อมูล)<br>" +
                        "ประเภทของ Linked List:<br>" +
                        "◾\uFE0F Singly Linked List → โหนดแต่ละตัวจะมีตัวชี้ไปยังโหนดถัดไป<br>" +
                        "◾\uFE0F Doubly Linked List → โหนดมีตัวชี้ไปทั้งด้านหน้าและด้านหลัง<br>" +
                        "◾\uFE0F Circular Linked List → โหนดสุดท้ายจะชี้ไปยังโหนดแรก</span><br>" +
                        "<h1><span style='color:Black'>ตัวอย่าง Code </span></h1>" +
                        "<br>" +
                        "<span style='color:#228B22'>Class Node :<br>" +
                        "\t   def __init__(self,data):<br>" +
                        "\t\t       self.data = data<br>" +
                        "\t\t       self.next = None<br>" +
                        "<br>" +
                        "class LinkedList:<br>" +
                        "\t   def __init__(self):<br>" +
                        "\t\t       self.head = none<br>" +
                        "\t   def push(self, new_data):<br>" +
                        "\t\t       new_node = Node(new_data)<br>" +
                        "\t\t       new_node.next = self.head<br>" +
                        "\t\t       self.head = new_node<br>" +
                        "\t   def printlist(self):<br>" +
                        " \t\t      temp = self.head<br>" +
                        " \t\t      while temp:<br>" +
                        "\t\t\t           print(temp.data, end=\" -> \")<br>" +
                        "\t\t\t\t           temp = temp.next<br>" +
                        "\t\t\t\t           print(\"None\")<br>" +
                        "<br>" +
                        "llist = LinkedList()<br>" +
                        "llist.push(10)<br>" +
                        "llist.push(20)<br>" +
                        "llist.push(30)<br>" +
                        "<br>" +
                        "print(\"Linked List : \")<br>" +
                        "llist.printList()</span><br>" +
                        "<h2><span style='color:Black'>Output</span></h2><br>" +
                        "<span style='color:#6A5ACD';>Linked List :<br>" +
                        "30 -> 20 -> 10 -> None</span><br>"
        });

        //บทที่ 5
        lessonData.put(4, new String[]{
                "บทที่ 5: Tree<br>" + "<font color='#6650A2'>━━━━━━━━━━━━━━━</font><br>",
                "<span style='color:BLACK'>Tree เป็นโครงสร้างข้อมูลที่ประกอบด้วย โหนด (Node) และ เส้นเชื่อม (Edge)<br>" +
                        "ระหว่างโหนด โดยมี โหนดราก (Root) เป็นจุดเริ่มต้น และโหนดอื่น ๆ เป็น Child Nodes และ Leaf Nodes (โหนดที่ไม่มีลูก)" +
                        "คุณสมบัติของ Tree:<br>" +
                        "◾\uFE0F Root Node → โหนดที่เป็นจุดเริ่มต้น<br>" +
                        "◾\uFE0F Parent Node → โหนดที่มีลูก<br>" +
                        "◾\uFE0F Child Node → โหนดที่มีพ่อแม่<br>" +
                        "◾\uFE0F Leaf Node → โหนดที่ไม่มีลูก<br>" +
                        "◾\uFE0F Depth → ระดับของโหนดจาก Root<br>" +
                        "◾\uFE0F Height → ระดับสูงสุดจาก Leaf ไปยัง Root<br>" +
                        "ประเภทของ Tree:<br>" +
                        "◾\uFE0F Binary Tree → ต้นไม้ที่แต่ละโหนดมีลูกได้สูงสุด 2 ตัว<br>" +
                        "◾\uFE0F Binary Search Tree (BST) → Binary Tree ที่มีคุณสมบัติว่า \"โหนดทางซ้ายของ Root มีค่าต่ำกว่า Root และโหนดทางขวามีค่าสูงกว่า Root\"<br>" +
                        "◾\uFE0F AVL Tree → Binary Search Tree ที่มีการรักษาความสมดุลของความสูงของแต่ละโหนด</span><br>" +
                        "<h1><span style='color:Black'>ตัวอย่าง Code </span></h1>" +
                        "<br>" +
                        "<span style='color:#228B22'>Class Node :<br>" +
                        "\t def __init__(self,key):<br>" +
                        "\t\t self.left = None<br>" +
                        "\t\t self.right = None<br>" +
                        "\t\t self.val = key<br>" +
                        "<br>" +
                        "def insert(root, key):<br>" +
                        "\t if root is None:<br>" +
                        "\t\t return Node(key)<br>" +
                        "\t else:<br>" +
                        "\t\t if key < root.val:<br>" +
                        "\t\t\t root.left = insert(root.left, key)<br>" +
                        "\t\t else:<br>" +
                        "\t\t\t root.right = insert(root.right, key)<br>" +
                        "\t return root<br>" +
                        "<br>" +
                        "def inorder(root):<br>" +
                        "\t if root:<br>" +
                        "\t\t inorder(root.left)<br>" +
                        "\t\t print(root.val, end=' ')<br>" +
                        "\t\t inorder(root.right)<br>" +
                        "<br>" +
                        "r= Node(10)<br>" +
                        "r= insert(r, 5)<br>" +
                        "r= insert(r, 15)<br>" +
                        "r= insert(r, 2)<br>" +
                        "r= insert(r, 7)<br>" +
                        "r= insert(r, 12)<br>" +
                        "r= insert(r, 20)<br>" +
                        "<br>" +
                        "print(\"In-order traversal ของ Binary Search Tree : \")<br>" +
                        "inorder(r)</span><br>" +
                        "<h2><span style='color:Black'>Output</span></h2><br>" +
                        "<span style='color:#6A5ACD';>In-order traversal ของ Binary Search Tree :<br>" +
                        "2 5 7 10 12 15 20</span><br>"

        });
    }
    public static String[] getLessonData(int lessonNumber) {
        return lessonData.getOrDefault(lessonNumber, new String[]{"",""});
    }
    public static int getLessonDataSize() {
        return lessonData.size();
    }
}
