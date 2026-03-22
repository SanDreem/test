public abstract class Book {

    private int id;
    private String author;
    private String title;
    private int year;

    public abstract String getInfo();

    public Book(int id, String author, String title, int year) {
        this.id = id;
        this.author = author;
        this.title = title;
        this.year = year;
    }

    @Override
    public String toString() {
        return getInfo();
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }


    public int getYear() {
        return year;

    }
    public void setYear(int year) {
        this.year = year;
    }




}
