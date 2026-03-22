public class Book {
    private int id;
    private String name;
    private String author;
    private boolean availability;

    public Book(int id , String name , String author){
        this.id = id;
        this.name = name;
        this.author = author;
        this.availability = true;
    }

    public int getid(){
        return id;
    }
    public String getname(){
        return name;
    }
    public String getauthor(){
        return author;
    }
     public boolean isavailable() {
        return availability;
    }

    public void setAvailable(boolean available) {
        this.availability = available;
    }

    public void display(){
        System.out.println("Id" + id);
        System.out.println("NAME" + name);
        System.out.println("AUTHOR" + author);
        System.out.println("AVAILABILITY" + availability);
    }
}
