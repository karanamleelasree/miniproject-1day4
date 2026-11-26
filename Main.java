package LibrarySystem;

import java.util.*;
class Book{
private int id,copies;
private String name,author,category;
Book(int id,String n,String a,String c,int q){
this.id=id;name=n;author=a;category=c;copies=q;
}
int getId(){return id;}
String getName(){return name;}
int getCopies(){return copies;}
void setCopies(int q){copies=q;}
void display(){System.out.println(id+" "+name+" "+author+" "+category+" Copies:"+copies);}
}
class LibraryMember{
private int id;
private String name,contact;
LibraryMember(int i,String n,String c){id=i;name=n;contact=c;}
int getId(){return id;}
String getName(){return name;}
void displayMemberDetails(){System.out.println(id+" "+name+" "+contact);}
}
class Student extends LibraryMember{
String dept,year;
Student(int i,String n,String c,String d,String y){
super(i,n,c);dept=d;year=y;
}
void displayMemberDetails(){super.displayMemberDetails();System.out.println("Student "+dept+" "+year);}
}
class Faculty extends LibraryMember{
String dept,designation;
Faculty(int i,String n,String c,String d,String des){
super(i,n,c);dept=d;designation=des;
}
void displayMemberDetails(){super.displayMemberDetails();System.out.println("Faculty "+dept+" "+designation);}
}
class IssueRecord{
int bookId,memberId;
boolean active=true;
IssueRecord(int b,int m){bookId=b;memberId=m;}
}
abstract class LibraryOperations{
abstract void addBook(Book b);
abstract void displayBooks();
abstract void issueBook(int b,int m);
abstract void returnBook(int b,int m);
}
class Library extends LibraryOperations{
ArrayList<Book> books=new ArrayList<>();
ArrayList<LibraryMember> members=new ArrayList<>();
HashMap<Integer,Book> bookMap=new HashMap<>();
LinkedHashMap<Integer,IssueRecord> records=new LinkedHashMap<>();
HashSet<Integer> issued=new HashSet<>();
int recordId=1,memberId=1001;
void addBook(Book b){
if(bookMap.containsKey(b.getId()))System.out.println("Duplicate ID");
else{books.add(b);bookMap.put(b.getId(),b);System.out.println("Book Added");}
}
void displayBooks(){
for(Book b:books)b.display();
System.out.println("Total Books: "+books.size());
}
void searchBook(int id){
Book b=bookMap.get(id);
if(b==null)System.out.println("Book Not Found");
else b.display();
}
void addStudent(String n,String c,String d,String y){
members.add(new Student(memberId++,n,c,d,y));
System.out.println("Student Registered");
}
void addFaculty(String n,String c,String d,String des){
members.add(new Faculty(memberId++,n,c,d,des));
System.out.println("Faculty Registered");
}
void displayMembers(){
for(LibraryMember m:members)m.displayMemberDetails();
}
void searchMember(int id){
for(LibraryMember m:members)
if(m.getId()==id){m.displayMemberDetails();return;}
System.out.println("Member Not Found");
}
void issueBook(int b,int m){
Book book=bookMap.get(b);
boolean member=false;
for(LibraryMember x:members)if(x.getId()==m)member=true;
if(book==null||!member||book.getCopies()==0){System.out.println("Invalid Member/Book or No Copies");return;}
book.setCopies(book.getCopies()-1);
records.put(recordId++,new IssueRecord(b,m));
issued.add(b);
System.out.println("Book Issued Successfully");
}
void returnBook(int b,int m){
for(IssueRecord r:records.values())
if(r.bookId==b&&r.memberId==m&&r.active){
r.active=false;
bookMap.get(b).setCopies(bookMap.get(b).getCopies()+1);
boolean still=false;
for(IssueRecord x:records.values())if(x.bookId==b&&x.active)still=true;
if(!still)issued.remove(b);
System.out.println("Book Returned");
return;
}
System.out.println("No Active Issue Found");
}
void displayIssued(){
for(IssueRecord r:records.values())
System.out.println("Member:"+r.memberId+" Book:"+r.bookId+" "+bookMap.get(r.bookId).getName()+" Status:"+(r.active?"Issued":"Returned"));
}
void report(){
int copies=0,active=0;
for(Book b:books){
copies+=b.getCopies();
if(b.getCopies()==0)System.out.println("Unavailable: "+b.getName());
}
for(IssueRecord r:records.values())if(r.active)active++;
System.out.println("Books: "+books.size()+" Members: "+members.size());
System.out.println("Active Issues: "+active+" Available Copies: "+copies);
}
}
public class Main{
static Scanner sc=new Scanner(System.in);
static Library l=new Library();
public static void main(String[] args){
int ch;
do{
System.out.println("\n1.Add Book 2.Display Books 3.Search Book 4.Register Student");
System.out.println("5.Register Faculty 6.Display Members 7.Search Member");
System.out.println("8.Issue Book 9.Return Book 10.Issued Books 11.Report 12.Exit");
System.out.print("Choice: ");ch=sc.nextInt();sc.nextLine();
switch(ch){
case 1:
System.out.print("ID: ");int id=sc.nextInt();sc.nextLine();
System.out.print("Name: ");String n=sc.nextLine();
System.out.print("Author: ");String a=sc.nextLine();
System.out.print("Category: ");String c=sc.nextLine();
System.out.print("Copies: ");int q=sc.nextInt();sc.nextLine();
if(q>=0)l.addBook(new Book(id,n,a,c,q));else System.out.println("Invalid Copies");
break;
case 2:l.displayBooks();break;
case 3:System.out.print("Book ID: ");l.searchBook(sc.nextInt());sc.nextLine();break;
case 4:
System.out.print("Name: ");n=sc.nextLine();
System.out.print("Contact: ");c=sc.nextLine();
System.out.print("Department: ");String d=sc.nextLine();
System.out.print("Year: ");String y=sc.nextLine();
l.addStudent(n,c,d,y);break;
case 5:
System.out.print("Name: ");n=sc.nextLine();
System.out.print("Contact: ");c=sc.nextLine();
System.out.print("Department: ");d=sc.nextLine();
System.out.print("Designation: ");String des=sc.nextLine();
l.addFaculty(n,c,d,des);break;
case 6:l.displayMembers();break;
case 7:System.out.print("Member ID: ");l.searchMember(sc.nextInt());sc.nextLine();break;
case 8:
System.out.print("Book ID: ");id=sc.nextInt();
System.out.print("Member ID: ");int m=sc.nextInt();sc.nextLine();
l.issueBook(id,m);break;
case 9:
System.out.print("Book ID: ");id=sc.nextInt();
System.out.print("Member ID: ");m=sc.nextInt();sc.nextLine();
l.returnBook(id,m);break;
case 10:l.displayIssued();break;
case 11:l.report();break;
case 12:System.out.println("Exit");break;
default:System.out.println("Invalid Choice");
}
}while(ch!=12);
}
}
