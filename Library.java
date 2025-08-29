 //librarymanagement system
 // base class Item -> title, author. display()
 //book-> genre is private , 
 //constructor(initalize title, author, genre) -> super display()
 //borrowed -> private borrowed date, private due date, constructor(initalize title, author, genre, borrowed date, due date) -> super display()
 abstract class Items{
    private String title;
    private String author;
     Items(String title, String author) {
        this.title = title;
        this.author = author;
    }
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
    abstract void display(); 

 }

 class Book extends Items implements Borrowable {
    private String genre;
    public String getGenre() {
        return genre;
    }

    Book(String title, String author, String genre) {
        super(title, author);
        this.genre = genre;
    }

   public  void display() {
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Genre: " + getGenre());
    }
    public void borrow() {
        System.out.println("The book '" + getTitle() + "' is borrowed by someone .");
    }
 }
 class Borrowed extends Book {
    private String borrowerName;
    private String dueDate;
    public String getBorrowerName() {
        return borrowerName;
    }
    public String getdueDate() {
        return dueDate;
    }
    Borrowed(String title, String author, String genre, String borrowerName, String dueDate){
        super(title, author, genre);
        this.borrowerName = borrowerName;
        this.dueDate = dueDate;
    }

   public void display(){
        super.display();
        System.out.println("Borrower Name: " + getBorrowerName());
        System.out.println("Due Date: " + getdueDate());
    }

   
 }
interface Borrowable{
    void borrow();
}

 class Library{
    public static void main(String args[]){
        // Borrowed borrowe = new Borrowed("The Nothern Blade", "chong seong young", "Fantasy", "Rintaro", "2025-08-15");
        // borrowe.display();
        // borrowe.borrow();
        Items[] i = new Book[3];
        i[0] = new Borrowed("The Nothern Blade", "chong seong young", "Fantasy", "Rintaro", "2025-08-15");
        i[1] = new Book("The Silent Patient", "Alex Michaelides", "Thriller");
        i[2] = new Book("The Alchemist", "Paulo Coelho", "Adventure");
        System.out.println("Displaying item details:");
        for (Items it : i) {
            System.out.println();
            it.display();
        }      

    
    }
 }
