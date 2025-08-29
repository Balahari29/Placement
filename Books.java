class Books extends Items{
    private String genre;
    public String getGenre() {
        return genre;
    }

    Books(String title, String author, String genre) {
        super(title, author);
        this.genre = genre;
    }

   public  void display() {
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Genre: " + getGenre());
    }
 }