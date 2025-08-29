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
