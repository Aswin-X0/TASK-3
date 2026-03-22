import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library(100);

        int choice = 0;

        while (choice != 5 ) {
            System.out.println("________LIBRARY__MENU___________");
            System.out.println("1.ADD BOOK.");
            System.out.println("2.REMOVE BOOK");
            System.out.println("3.SEARCH BOOK");
            System.out.println("4.DISPLAY BOOK");
            System.out.println("Choose Action");  
        
            choice = sc.nextInt();
        
        if (choice == 1) {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        Book newBook = new Book(id, title, author);
        library.AddBook(newBook);
        
    }

    else if (choice == 2) {
        System.out.print("Enter Book ID to remove: ");
        int removeID = sc.nextInt();
        library.RemoveBook(removeID);
        System.out.println("book removed");
}
    else if (choice == 3) {
        System.out.println("Enter the name of the Book");
        String name = sc.nextLine();
        library.SearchBook(name);  
    }
    else if(choice == 4){
        System.out.println("displaying books");
        library.display();
    }
    else{
        System.out.println("exit");
    }
}
    }


}
