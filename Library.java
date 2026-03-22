public class Library {

    private Book[] books;
    private int count;

    public Library(int size){
        books = new Book[size];
        count = 0;
    }

    public void AddBook(Book book){
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
}

    public void RemoveBook(int id){
        for (int i = 0; i < count; i++) {
            if (books[i].getid() == id) {
                books[i] = books[count - 1]; 
                books[count - 1] = null;    
                count--;
                System.out.println("Book removed successfully!");
                return;
    }
}
}
    public void SearchBook(String name){
        if (count == 0 ) {
            System.out.println("No books available ");
            return;      
        }
     for (int i = 0; i < count; i++) {
        if (books[i].getname().equals(name)) {
            System.out.println("Book found:");
            books[i].display();
            return;
        }
    }
    System.out.println("NO BOOK Found");
}

    public void display(){
        if (count == 0) {
            System.out.println("No Available books");
            return;
        }
        for (int i = 0; i < count; i++) {
            books[i].display();
        }

    }   
}

