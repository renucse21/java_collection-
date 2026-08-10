import java.util.Scanner;
public class p001
{
    Scanner sc = new Scanner(System.in);
    p001()
    {
        System.out.println("Constructor called");
    }
    p001(int t)
    {
        System.out.println("Constructor with parameter called iNt");
    }
    p001(String s)
    {
        System.out.println("Constructor with parameter called String");
    }
    p001(float f)
    {
        System.out.println("Constructor with parameter called float");
    }

    public static void main(String[] args) {
       
      new p001 (new p001(new p001(new p001().sc.next