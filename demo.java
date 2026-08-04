

class Demo
{
 public static void main(String arg[ ])
{
 System.out.println("Hello world");
 Date d = new Date();
 System.out.println(d);
 int h = d.getHours();
 if( h < 12 )
   System.out.println("Good morning");
 else
   System.out.println("Have a nice day");
}
}
