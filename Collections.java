import java.util.*;
class Collections{
static ArrayList<Integer> id=new ArrayList<>();
static ArrayList<String> name=new ArrayList<>();
static ArrayList<Integer> marks=new ArrayList<>();
static LinkedList<String> attendance=new LinkedList<>();
static Scanner sc=new Scanner(System.in);
public static void main(String[] args){
int ch;
do{
System.out.println("\n1.Add 2.Display 3.Search 4.Update 5.Remove 6.Attendance 7.Show Attendance 8.Remove Attendance 9.Statistics 10.Sort 11.Exit");
System.out.print("Choice: ");
ch=sc.nextInt();sc.nextLine();
switch(ch){
case 1:add();break;
case 2:display();break;
case 3:search();break;
case 4:update();break;
case 5:remove();break;
case 6:attend();break;
case 7:System.out.println(attendance);break;
case 8:System.out.print("Name: ");attendance.remove(sc.nextLine());break;
case 9:stats();break;
case 10:sort();break;
case 11:System.out.println("Exit");break;
default:System.out.println("Invalid Choice");
}
}while(ch!=11);
}
static void add(){
System.out.print("ID: ");id.add(sc.nextInt());sc.nextLine();
System.out.print("Name: ");name.add(sc.nextLine());
System.out.print("Marks: ");int m=sc.nextInt();sc.nextLine();
if(m>=0&&m<=100){marks.add(m);System.out.println("Added");}
else{id.remove(id.size()-1);name.remove(name.size()-1);System.out.println("Invalid Marks");}
}
static void display(){
for(int i=0;i<name.size();i++)
System.out.println(id.get(i)+" "+name.get(i)+" "+marks.get(i));
System.out.println("Total: "+name.size());
}
static void search(){
System.out.print("Name: ");String n=sc.nextLine();
int i=name.indexOf(n);
if(i!=-1)System.out.println(id.get(i)+" "+name.get(i)+" "+marks.get(i));
else System.out.println("Not Found");
}
static void update(){
System.out.print("Name: ");int i=name.indexOf(sc.nextLine());
if(i!=-1){System.out.print("New Marks: ");marks.set(i,sc.nextInt());sc.nextLine();System.out.println("Updated");}
else System.out.println("Not Found");
}
static void remove(){
System.out.print("Name: ");int i=name.indexOf(sc.nextLine());
if(i!=-1){attendance.remove(name.get(i));id.remove(i);name.remove(i);marks.remove(i);System.out.println("Removed");}
else System.out.println("Not Found");
}
static void attend(){
System.out.print("Name: ");String n=sc.nextLine();
if(name.contains(n)&&!attendance.contains(n)){attendance.add(n);System.out.println("Attendance Added");}
else System.out.println("Invalid or Already Present");
}
static void stats(){
if(marks.isEmpty())return;
int sum=0,high=java.util.Collections.max(marks),low=java.util.Collections.min(marks),count=0;
for(int m:marks){sum+=m;if(m>75)count++;}
System.out.println("Highest: "+high);
System.out.println("Lowest: "+low);
System.out.println("Average: "+(double)sum/marks.size());
System.out.println("Above 75: "+count);
}
static void sort(){
ArrayList<String>s=new ArrayList<>(name);
java.util.Collections.sort(s);System.out.println("Sorted: "+s);
java.util.Collections.reverse(s);System.out.println("Reverse: "+s);
}
}