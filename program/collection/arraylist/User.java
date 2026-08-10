import java.util.*;
class Students
{
private int id;
private String name;
private int marks;
Students()
{}
Students(int id, String name,int marks)
{
    this.id=id;
    this.name=name;
    this.marks=marks;
}
void set(int id,String name,int marks)
{
    this.id=id;
    this.name=name;
    this.marks=marks;
}
void display(){
    System.out.println(id+" | "+name+" | "+marks);
}
}
class User 
{
   public static void main(String[] args)
   {
      
       ArrayList<Students> list=new ArrayList<>();
       Students s1 = new Students(1, "Suresh", 25);
       Students s2=new Students();
       s2.set(2, "Mukesh", 33);
       list.add(s1);
       list.add(s2);
       for(Students x: list){
               x.display();
       }
   }
}