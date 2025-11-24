package COM.Smart_Library;

import java.util.Scanner;



public class LibraryApp {
   static  Scanner sc=new Scanner(System.in);
     static Library library=new Library();
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n ======Library Menu =========");
            System.out.println("1.Add Book");
            System.out.println("2.Add Magazine");
            System.out.println("3.View All Items");
            System.out.println("4.Search by Id ");
            System.out.println("5.Exit");
            System.out.println("Chosse :");

            switch (sc.nextLine()) {
                case "1":
                    addBook();
                    break;
                case "2":
                    addMagazine();
                    break;
                case "3":
                    library.listItems();
                    break;
                case "4":
                    search();
                    break;
                case "5":
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }


    }

    private static void addBook(){

        System.out.println("ID : ");
        String id=sc.nextLine();
        System.out.println("Title : ");
        String title=sc.nextLine();
        System.out.println("Author :");
        String author=sc.nextLine();

        library.addItem(new  Book(id ,title,author));

    }

    private static void addMagazine(){
        System.out.print("Id :");
        String id=sc.nextLine();
        System.out.print("Title :");
        String title=sc.nextLine();
        System.out.print("Issue Number ");
        int issue = Integer.parseInt(sc.nextLine());

        library.addItem(new Magazine(id,title,issue));

    }

    private static void search(){
        System.out.print("Enter id :");;
        LibraryItem item=library.findById(sc.nextLine());
        if(item==null)System.out.print("NOT FOUND ");
        else item.displayDetails();
    }


}
