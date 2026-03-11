import java.util.*;
class Array
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter size");
int l=sc.nextInt();
int a[]=new int[l];
System.out.println("Enter Elements");
for(int i=0;i<l;i++)
{
a[i]=sc.nextInt();
}
for(int i=0;i<l;i++)
{
System.out.println(a[i]);
}
}
}
