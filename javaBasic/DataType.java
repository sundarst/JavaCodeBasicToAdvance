package javaBasic;

enum Colour{
	
	RED,BLUE,GREEN;
}



class Student
{
	byte num=10;
	short num1=12334;
	int number=145;
	String str="words";
	char chars='s';
	
	boolean found=false;
	float floatNum=12334.14f;
	long longNum=12334;
	double doubleNum=1234.45;

}


public class DataType {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student student= new Student();
		System.out.println(student.num);
		System.out.println(student.str);
//		
//		Colour colour = Colour.RED;
//		System.out.println(colour);
	}

}

/*1.A Data type tells java what kind of data a variable can store.And how much memory it needs 
 *
 *2.Java has two type of data type
 *
 *---> primitive data type 
 *---> Non primitive data type  ---- 1)Derived 2)use define
 *
 *primitive data type       	1 byte = 8 bit 						range 2^n-1 <--> 2^n-1-1
 *
 *1---> byte === 1 byte   2^7-->2^7-1 == -128 to 128
 *
 *2---> short == 2 byte   2^15-->2^15-1 =  - 32768 to 32768
 *
 *3---> int == 4 byte   -2^31-->2^31-1
 *
 *4---> long === 8 byte
 *
 *5---> float === 4 byte
 *
 *6---> double === 8 byte
 *
 *7---> char === 2 byte
 *
 *8---> boolean === 1 byte
 *
 *Non- primitive data type
 *
 *Non-primitive data type are use to store memory address of an object and its attribute and that can be
 *create  either by java (or) user
 * 
 *1)Derived (Build in) 
 *
 *This are provide by the java library
 *	String,Array,class,Interface,object,StringBuffer,StringBuilder,Scanner,ArrayList,HashMap,
 *LinkedList,Date,Math,file,Thread
 *
 *2)User-Define Non-primitive
 *
 *Java gives keyword we use them can create user define data type 
 *	class(your own class)
 *	interface(your own interface)
 *	 custom array (default size of array fixed at time of creation )
 ENUM:
 
 
 
 
 
 enum
 	In Java, the enum keyword (short for enumeration) defines a special type of class that represents a fixed group of named constants. 
	real time project Example:
	public enum ApprovalStatus {
    PENDING,
    ACCEPTED,
    DECLINED
}
	Yes, you can write the exact same thing using a regular class, because behind the scenes, the Java compiler actually translates an enum into
a specialized final class.

public final class OrderStatus {
    // 1. Pre-defined constant instances
    public static final OrderStatus PENDING = new OrderStatus("PENDING", 0);
    public static final OrderStatus PROCESSING = new OrderStatus("PROCESSING", 1);
    public static final OrderStatus SHIPPED = new OrderStatus("SHIPPED", 2);
    public static final OrderStatus DELIVERED = new OrderStatus("DELIVERED", 3);

	
Why enum is still better than doing this manually
	Even though both approaches give you type safety (a method expecting OrderStatus won't accept a random String), using enum gives you major advantages:
• 	Zero boilerplate: You write 6 lines instead of 25+ lines.


You call an enum without new because enum constants are already pre-created static objects,whereas a regular class requires new to create an object from scratch.
Here is how Java handles them differently under the hood:

1. Regular Class (new Student())

A normal class is just a blueprint. When you run your program, no Student objects exist in memory until you explicitly build one using the new keyword.
• Memory: new Student() allocates fresh memory and runs the constructor.
• Access: You use the object variable (student.num) to access its properties.

2. Enum (Colour.RED)

An enum represents a fixed set of constants. When Java loads the Colour enum, it automatically creates the RED, BLUE, and GREEN objects for you behind the scenes and marks them as public static final.
• No new allowed: Java blocks you from using new Colour() so nobody can create extra, unauthorized colors (like Colour.PURPLE).
• Static access: Because RED is static, it belongs to the Colour type itself rather than an instance. You access it directly using the dot operator (Colour.RED), just like calling Math.PI.
*
Yes, you nailed it. You use an enum specifically when a field's possible values are a fixed, constant set that will never change at runtime.

 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
