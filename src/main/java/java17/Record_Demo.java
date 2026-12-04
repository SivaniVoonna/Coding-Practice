package main.java.java17;

record Record_Employee(int id, String name) {
}

public class Record_Demo
{
public static void main(String[] args) {
Record_Employee emp = new Record_Employee(101, "John");
System.out.println(emp.id());   // 101
System.out.println(emp.name()); // John
System.out.println(emp); 
}

}