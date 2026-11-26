
import java.util.*;
class ProductInventorySystem{
static HashMap<Integer,Integer> inventory=new HashMap<>();
static HashMap<Integer,String> names=new HashMap<>(),categories=new HashMap<>();
static HashMap<Integer,Double> prices=new HashMap<>();
static HashSet<String> cat=new HashSet<>();
static LinkedHashSet<String> recent=new LinkedHashSet<>();
static Scanner sc=new Scanner(System.in);
public static void main(String[] args){
int ch;
do{
System.out.println("\n1.Add 2.Display 3.Search 4.Update 5.Sell 6.Remove");
System.out.println("7.Add Category 8.Categories 9.Sorted Categories");
System.out.println("10.Recent Products 11.Report 12.Exit");
System.out.print("Choice: ");ch=sc.nextInt();sc.nextLine();
switch(ch){
case 1:add();break;
case 2:display();break;
case 3:search();break;
case 4:update();break;
case 5:sell();break;
case 6:remove();break;
case 7:addCategory();break;
case 8:showCategories();break;
case 9:sorted();break;
case 10:System.out.println(recent);break;
case 11:report();break;
case 12:System.out.println("Exit");break;
default:System.out.println("Invalid Choice");
}
}while(ch!=12);
}
static void add(){
System.out.print("ID: ");int id=sc.nextInt();sc.nextLine();
if(inventory.containsKey(id)){System.out.println("ID Already Exists");return;}
System.out.print("Name: ");String n=sc.nextLine();
System.out.print("Category: ");String c=sc.nextLine();
System.out.print("Price: ");double p=sc.nextDouble();
System.out.print("Quantity: ");int q=sc.nextInt();sc.nextLine();
if(p<0||q<0){System.out.println("Invalid Values");return;}
names.put(id,n);categories.put(id,c);prices.put(id,p);
inventory.put(id,q);cat.add(c);recent.add(n);
System.out.println("Product Added");
}
static void display(){
if(inventory.isEmpty()){System.out.println("No Products");return;}
for(int id:inventory.keySet())
System.out.println(id+" "+names.get(id)+" "+categories.get(id)+" "+prices.get(id)+" "+inventory.get(id));
System.out.println("Total Products: "+inventory.size());
}
static void search(){
System.out.print("ID: ");int id=sc.nextInt();sc.nextLine();
if(inventory.containsKey(id))
System.out.println(names.get(id)+" Price: "+prices.get(id)+" Quantity: "+inventory.get(id));
else System.out.println("Product Not Found");
}
static void update(){
System.out.print("ID: ");int id=sc.nextInt();
if(inventory.containsKey(id)){
System.out.print("New Quantity: ");int q=sc.nextInt();sc.nextLine();
if(q>=0){inventory.put(id,q);System.out.println("Updated");}
else System.out.println("Invalid Quantity");
}else{sc.nextLine();System.out.println("Not Found");}
}
static void sell(){
System.out.print("ID: ");int id=sc.nextInt();
if(inventory.containsKey(id)){
System.out.print("Quantity Sold: ");int q=sc.nextInt();sc.nextLine();
if(q>0&&q<=inventory.get(id)){
inventory.put(id,inventory.get(id)-q);
System.out.println("Sale Completed! Remaining: "+inventory.get(id));
}else System.out.println("Insufficient Stock or Invalid Quantity");
}else{sc.nextLine();System.out.println("Not Found");}
}
static void remove(){
System.out.print("ID: ");int id=sc.nextInt();sc.nextLine();
if(inventory.containsKey(id)){
inventory.remove(id);names.remove(id);categories.remove(id);prices.remove(id);
System.out.println("Product Removed");
}else System.out.println("Not Found");
}
static void addCategory(){
System.out.print("Category: ");String c=sc.nextLine();
if(cat.add(c))System.out.println("Category Added");
else System.out.println("Category Already Exists");
}
static void showCategories(){
System.out.println(cat);System.out.println("Total: "+cat.size());
}
static void sorted(){
TreeSet<String> t=new TreeSet<>(cat);
System.out.println("Sorted: "+t);
if(!t.isEmpty()){
System.out.println("First: "+t.first());
System.out.println("Last: "+t.last());
System.out.println("Descending: "+t.descendingSet());
}
}
static void report(){
if(inventory.isEmpty()){System.out.println("No Products");return;}
int total=0,high=-1,hid=0;
for(int id:inventory.keySet()){
int q=inventory.get(id);total+=q;
if(q<5)System.out.println("Low Stock: "+names.get(id)+" "+q);
if(q>high){high=q;hid=id;}
}
display();
System.out.println("Total Units: "+total);
System.out.println("Highest Stock: "+names.get(hid)+" "+high);
showCategories();
}
}
