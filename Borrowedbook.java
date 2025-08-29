class Borrowedbook extends Books {
    private String borrowerName;
    private String dueDate;
    public String getBorrowerName() {
        return borrowerName;
    }
    public String getdueDate() {
        return dueDate;
    }
    Borrowedbook(String title, String author, String genre, String borrowerName, String dueDate) {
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