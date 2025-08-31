package com.example.mobileapplication_teachingmedia_project;

import java.util.ArrayList;
import java.util.List;

public class QuizData {
    public static List<Quiz> getQuestions(int lessonNumber) {
        List<Quiz> questions = new ArrayList<>();
        switch (lessonNumber) {
            case 0:
                questions.add(new Quiz(
                   "ข้อที่ 1 Data Structure มีหน้าที่หลักคืออะไร?  ",
                        new String[]{"ใช้จัดเก็บและจัดระเบียบข้อมูลเพื่อให้สามารถเข้าถึงและจัดการได้อย่างมีประสิทธิภาพ",
                        "ใช้เพื่อทำให้โค้ดมีสีสันและอ่านง่ายขึ้น",
                        "ใช้เพื่อแสดงผลกราฟิกและภาพเคลื่อนไหว",
                        "ใช้เพื่อช่วยให้ภาษาคอมพิวเตอร์ทำงานได้เร็วขึ้น"},0
                ));

                questions.add(new Quiz(
                        "ข้อที่ 2 โครงสร้างข้อมูลที่กล่าวถึงในบทแรกมีทั้งหมดกี่ประเภท?",
                        new String[]{"2 ประเภท",
                                "3 ประเภท ",
                                "4 ประเภท ",
                                "5 ประเภท "},2
                ));

                questions.add(new Quiz(
                        "ข้อที่ 3 เหตุใดการเลือกใช้โครงสร้างข้อมูลที่เหมาะสมจึงมีความสำคัญ?",
                        new String[]{"เพราะช่วยให้โปรแกรมทำงานได้เร็วขึ้นและใช้ทรัพยากรระบบน้อยลง ",
                                "เพราะช่วยให้โค้ดสั้นลงและอ่านง่ายขึ้น",
                                "เพราะช่วยให้คอมพิวเตอร์แสดงผลได้สวยงามขึ้น",
                                "เพราะช่วยให้สามารถเขียนโปรแกรมได้โดยไม่ต้องใช้ตัวแปร"},0
                ));

                questions.add(new Quiz(
                        "ข้อที่ 4 ตัวอย่างของโครงสร้างข้อมูลที่กล่าวถึงในบทแรก **ไม่รวมถึงข้อใด**?  ",
                        new String[]{"Stack",
                                "Queue",
                                "Tree",
                                "Hash Table"},3
                ));

                questions.add(new Quiz(
                        "ข้อที่ 5 ข้อใด **ไม่ถูกต้อง** เกี่ยวกับ Data Structure?  ",
                        new String[]{"Data Structure เป็นแนวคิดที่ใช้เฉพาะกับภาษาโปรแกรมบางภาษาเท่านั้น ",
                                "การเลือกใช้ Data Structure ที่เหมาะสมช่วยให้โปรแกรมทำงานได้ดีขึ้น",
                                "Data Structure มีหลายประเภท เช่น Stack, Queue, Linked List และ Tree  ",
                                "Data Structure ใช้ในการจัดเก็บและจัดระเบียบข้อมูล  "},0
                ));
                break;

            case 1:
                questions.add(new Quiz(
                        "ข้อที่ 1 หลักการทำงานของ Stack คืออะไร?",
                        new String[]{"First In First Out (FIFO)",
                                "Last In First Out (LIFO)",
                                "Random Access",
                                "Circular Access"},1
                ));

                questions.add(new Quiz(
                        "ข้อที่ 2 คำสั่งใดใช้ในการนำข้อมูลออกจาก Stack? ",
                        new String[]{"enqueue()",
                                "dequeue()",
                                "push()",
                                "pop()"},3
                ));

                questions.add(new Quiz(
                        "ข้อที่ 3 สถานการณ์ใดเหมาะกับการใช้ Stack?",
                        new String[]{"การจัดการคิวลูกค้า ",
                                "การย้อนกลับ (Undo) ในโปรแกรม",
                                "การค้นหาข้อมูลในฐานข้อมูล",
                                "การจัดลำดับความสำคัญของงาน"},1
                ));

                questions.add(new Quiz(
                        "ข้อที่ 4 โครงสร้างข้อมูลใดทำงานคล้ายกับ Stack มากที่สุด?",
                        new String[]{"Queue",
                                "Linked List",
                                "Array",
                                "Tree"},2
                ));

                questions.add(new Quiz(
                        "ข้อที่ 5 หากต้องการตรวจสอบว่าวงเล็บในนิพจน์ ทางคณิตศาสตร์ถูกต้องหรือไม่ " +
                                "ควรใช้โครงสร้างข้อมูลใด?",
                        new String[]{"Queue",
                                "Stack",
                                "Linked List",
                                "Graph"},1
                ));
                break;

            case 2:
                questions.add(new Quiz(
                        "ข้อที่ 1 หลักการทำงานของ Queue คืออะไร?",
                        new String[]{"First In First Out (FIFO)",
                                "Last In First Out (LIFO)",
                                "Random Access",
                                "Circular Access"},0
                ));

                questions.add(new Quiz(
                        "ข้อที่ 2 คำสั่งใดใช้ในการเพิ่มข้อมูลเข้าไปใน Queue?",
                        new String[]{"enqueue()",
                                "dequeue()",
                                "push()",
                                "pop()"},0
                ));

                questions.add(new Quiz(
                        "ข้อที่ 3 สถานการณ์ใดเหมาะกับการใช้ Stack?",
                        new String[]{"การย้อนกลับ (Undo) ในโปรแกรม",
                                "การจัดการคิวลูกค้าในร้านค้า",
                                "การเรียงลำดับข้อมูล",
                                "การจัดลำดับความสำคัญของงาน"},1
                ));

                questions.add(new Quiz(
                        "ข้อที่ 4 โครงสร้างข้อมูลใดทำงานคล้ายกับ Queue มากที่สุด?",
                        new String[]{"Stack",
                                "Linked List",
                                "Array",
                                "Tree"},1
                ));

                questions.add(new Quiz(
                        "ข้อที่ 5 หากต้องการจัดการงานที่เข้ามาตามลำดับเวลา ควรใช้โครงสร้างข้อมูลใด?" +
                                "ควรใช้โครงสร้างข้อมูลใด?",
                        new String[]{"Stack",
                                "Queue",
                                "Linked List",
                                "Graph"},0
                ));
                break;

            case 3:
                questions.add(new Quiz(
                        "ข้อที่ 1 Linked List แตกต่างจาก Array อย่างไร?",
                        new String[]{"Linked List มีขนาดคงที่ ส่วน Array มีขนาดเปลี่ยนแปลงได้",
                                "การเข้าถึงข้อมูลใน Linked List ทำได้รวดเร็วกว่า Array",
                                "Linked List ใช้หน่วยความจำต่อเนื่อง ส่วน Array ไม่จำเป็นต้องใช้หน่วยความจำต่อเนื่อง",
                                "Linked List ไม่จำเป็นต้องใช้หน่วยความจำต่อเนื่อง ส่วน Array ต้องใช้หน่วยความจำต่อเนื่อง"},3
                ));

                questions.add(new Quiz(
                        "ข้อที่ 2 โครงสร้างของ Node ใน Singly Linked List ประกอบ" +
                                "ด้วยอะไรบ้าง?",
                        new String[]{"ข้อมูล (Data) เท่านั้น",
                                "ข้อมูล (Data) และตัวชี้ (Pointer) ไปยัง Node ก่อนหน้า",
                                "ข้อมูล (Data) และตัวชี้ (Pointer) ไปยัง Node ถัดไป",
                                "ข้อมูล (Data) และตัวชี้ (Pointer) ไปยัง Node ก่อนหน้าและถัดไป"},2
                ));

                questions.add(new Quiz(
                        "ข้อที่ 3 การเพิ่ม Node ใหม่ที่จุดเริ่มต้นของ Singly Linked List ต้องทำอย่างไร?",
                        new String[]{"เปลี่ยน Pointer ของ Node ใหม่ให้ชี้ไปยัง Node แรกเดิม และปรับหัว (Head) ให้ชี้ไปยัง Node ใหม่",
                                "เปลี่ยน Pointer ของ Node แรกเดิมให้ชี้ไปยัง Node ใหม่",
                                "เปลี่ยน Pointer ของ Node สุดท้ายให้ชี้ไปยัง Node ใหม่",
                                "ไม่มีวิธีเพิ่ม Node ที่จุดเริ่มต้นของ Singly Linked List"},0
                ));

                questions.add(new Quiz(
                        "ข้อที่ 4 ข้อดีของ Linked List เมื่อเทียบกับ Array คืออะไร?",
                        new String[]{"การเข้าถึงข้อมูลทำได้รวดเร็วกว่า",
                                "ใช้หน่วยความจำน้อยกว่าเสมอ",
                                "ขนาดสามารถปรับเปลี่ยนได้ตามต้องการ",
                                "การค้นหาข้อมูลทำได้มีประสิทธิภาพกว่า"},2
                ));

                questions.add(new Quiz(
                        "ข้อที่ 5 โครงสร้างข้อมูลใดที่เหมาะกับการใช้งานที่ต้องการเพิ่มและ" +
                                "ลบข้อมูลบ่อยครั้งในตำแหน่งต่างๆ?",
                        new String[]{"Array",
                                "Stack",
                                "Queue",
                                "Linked List"},3
                ));
                break;

            case 4:
                questions.add(new Quiz(
                        "ข้อที่ 1 โครงสร้างข้อมูลแบบ Tree มีลักษณะอย่างไร?",
                        new String[]{"เป็นลำดับของโหนดที่เชื่อมต่อกันในแนวเส้นตรง",
                                "เป็นกราฟที่ไม่มีทิศทาง",
                                "เป็นโครงสร้างแบบลำดับชั้นที่มีโหนดราก (Root) และโหนดย่อย (Child)",
                                "เป็นโครงสร้างที่มีการเชื่อมต่อระหว่างโหนดแบบสุ่ม"},2
                ));

                questions.add(new Quiz(
                        "ข้อที่ 2 Binary Search Tree (BST) มีคุณสมบัติอย่างไร?",
                        new String[]{"โหนดทุกตัวมีลูกไม่เกิน 3 ตัว",
                                "ค่าของโหนดทางซ้ายมีค่าน้อยกว่าโหนดแม่ และค่าของโหนดทางขวามีค่ามากกว่าโหนดแม่",
                                "ค่าของโหนดทางซ้ายมีค่ามากกว่าโหนดแม่ และค่าของโหนดทางขวามีค่าน้อยกว่าโหนดแม่",
                                "โหนดทุกตัวมีลูกไม่จำกัดจำนวน"},1
                ));

                questions.add(new Quiz(
                        "ข้อที่ 3 การท่องไปใน Tree แบบ In-order Traversal จะให้ผลลัพธ์อย่างไรใน BST?",
                        new String[]{"ค่าที่เรียงจากมากไปน้อย",
                                "ค่าที่เรียงจากน้อยไปมาก",
                                "ค่าที่เรียงแบบสุ่ม",
                                "ค่าที่เรียงตามลำดับการเพิ่มเข้าไป"},1
                ));

                questions.add(new Quiz(
                        "ข้อที่ 4 ข้อดีของการใช้ Tree ในการจัดเก็บข้อมูลคืออะไร?",
                        new String[]{"ใช้พื้นที่หน่วยความจำน้อยที่สุด",
                                "การค้นหาข้อมูลทำได้รวดเร็วในกรณีข้อมูลมีโครงสร้างที่ดี",
                                "เหมาะสำหรับการจัดเก็บข้อมูลแบบเชิงเส้น",
                                "Tree ไม่เหมาะกับการใช้งานจริง เนื่องจากซับซ้อนเกินไป"},3
                ));

                questions.add(new Quiz(
                        "ข้อที่ 5 ในโครงสร้างข้อมูลแบบ Tree โหนดที่ไม่มีลูกเรียกว่าอะไร?",
                        new String[]{"Root Node",
                                "Parent Node",
                                "Child Node",
                                "Leaf Node"},3
                ));
                break;


        }
        return questions;
    }
}
