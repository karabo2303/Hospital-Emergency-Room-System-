HOSPITAL EMERGENCY ROOM SYSTEM (JAVA)

PURPOSE
Shows how a custom queue and stack, both built on a linked list, can manage an emergency room.

FILES
Patient.java              Name and emergency status (marked (E) in output).
HospitalERSystem.java     Admit, treat, undo and display.
QueueAsMyLinkedList.java  Waiting patients (first in, first out).
StackAsMyLinkedList.java  Treatment history (last in, first out).
MyLinkedList.java         The linked list both are built on.
TestHospitalER.java       Test program.

HOW IT WORKS
Normal patients join the back of the queue. Emergency patients go ahead of normal patients, but behind emergencies already waiting. Treating a patient moves them from the queue to the stack. Undo pops the last treated patient and returns them to the front of the queue.

METHODS ADDED
addFront() supports undo. size() and isEmpty() report the state of the queue and stack.

HOW TO RUN
  javac *.java
  java TestHospitalER
