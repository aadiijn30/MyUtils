import com.myutils.stdin.*;
class eg1psp
{
public static void main(String args[])
{
String name=Keyboard.readString("Enter string : ");
int x=Keyboard.readInt("Enter number: ");
int y=Keyboard.readInt("Enter another number: ");
int z=x+y;
System.out.println("the string you entered is : "+name);
System.out.println("sum is: "+z);
}
}
