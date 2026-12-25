package javaBasic;
import java.util.*;
//package javaBasic; //Syntax error on token "package", byte expected

class NIdentifer{}

public class Identifers {

	
//	 int 9sss; //Syntax error on token "9", delete this token
//	 void 9dog() {} //Syntax error on token "9d", delete this token
	public int $sss=10;  //1
	 int n_22ame; //2
	 
//	 int public; // 3  //Syntax error on token "public", invalid VariableDeclarator
//	 String void;      //Syntax error on token "public", invalid VariableDeclarator
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}

}
/*1.What is Identifier ?
 *To identify various program element they give as name Such as variable,constant,Array name,String name
 *,method name,class name etc... 
 * 
 *Rules for Naming Identifiers
 *1.Identifiers  must start with character (or) dollar symbol  (or) They cannot start with digit
 *
 *2.After first character identifier can contains any combination of letter (or) underscore (or) digits
 *
 *3.No other special symbol.other then dollar (or) underscore( _ ) are not allowed
 *
 *4.Keyword (or) reserved words can't be use as a identifier
 *
 *5.In practice this No limit on length
 */


/*2. Naming Conversion
 * class ---> OneTwoThree{}
 * 
 * Interface ---> OneTwoThree{}
 * 
 * Method Name ---> oneTwoThree
 * 
 * variable ---> int oneTwoThree
 * 
 * package ---> oneTwoThree
 * 
 * 
 * 3.Constant ---> final int ONE_TWO =12;
 * 
 * 4.Advantage of Identifiers
 * It improve the readability of code there by making code easer to read
 * 
 */



/* SourceFile
 *1.At most one public class.public class name must be the file name 
 * 
 *2.If file with no public class any name to the file 
 *
 *3.package statement must be first line in source code 
 *
 *4.Import statement between package and class
 *
 *5.Import statement apply to all the classes with source code file any of program
 * 
 * 
 * 
 * Extra topics: basic learning not need 
 * 
 * Example 1: Without public class
   File name: Test.java
   class Employee {

      public static void main(String[] args) {
        System.out.println("Hello Java");
     }
   }


  This is valid.
  You can also save the same code in:
  Demo.java or MyFile.java.
 * 
 *Remember this rule
	Class declaration	              File name
  -----------------------------------------------------------
	class Employee	                    Any valid .java name
	public class Employee	            Must be Employee.java
 -------------------------------------------------------------	
 * 
 * 
 * 
 * 
 * 
 * In Java, package and import have two different purposes.
 * 
 * 6)In Java, package and import have two different purposes.
 * 	- package →
 * 		 Defines which package your class belongs to.
 *  - import → 
 *  	Allows you to use a class from another package without writing its full package name every time.
 * What is full package name every time ?
 * Simple difference
- 	Without import: com.fuel.FuelService
- 	With import: FuelService

  i) com.fuel.FuelService service =
                new com.fuel.FuelService();
                
  ii)  FuelService service = new FuelService();             
 * 
 * 
 * 
 * 
 * 
 * */



/* why errro are say as token ?
 ஆமா நல்ல கேள்வி. “Token” தமிழ்ல நேரடி அர்த்தம் சொல்லணும்னா—“சின்ன 
 அடையாளம்”, “சான்று”, “குறி” அப்படின்னு சொல்லலாம். ஆனா programming-ல token 
 அப்படின்னா அது code-ஐ compiler / interpreter படிக்கும்போது உடைக்கிறது சின்ன சின்ன 
 meaningful pieces மாதிரி. உதாரணத்துக்கு இந்த line பாருங்க: int age = 26; இதை tokens-ஆ
  உடைச்சா int, age, =, 26, ; — இவங்க எல்லாமே தனித்தனி அர்த்தம் உள்ள “tokens”.
   ஏன் இது முக்கியம் நா, compiler-க்கு code ஒரு பெரிய text இல்ல; அது ஒரு structure. அந்த 
   structure-ஐ புரிஞ்சுக்க tokens தேவை. தமிழ்ல ஒப்பிடணும்னா, ஒரு வாக்கியத்தை 
   சொற்களா பிரிச்சு படிக்கிற மாதிரி. மனிதன் “விளக்கம்” பார்க்கிறான். Compiler “ வடிவம்” 
   பார்க்கிறது. அதுக்காக தான் அந்த வார்த்தை அடிக்கடி வரும்.
 * 
 * */
 
