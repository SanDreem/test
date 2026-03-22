public class PrintedBook extends Book {
    private int pages;

    public PrintedBook(int id, String author, String title, int year, int pages) {
        super(id, title, author, year);
        this.pages = pages;
    }

    @Override
    public String getInfo() {
        return("(Печатная книга) \n " + "Айди: " + getId() + "\n" +  "Автор: " + getAuthor() + "\n" + "Название: " + getTitle() + "\n" + "Год выпуска: " + getYear() + "\n" + "Кол-во страниц: " + pages) + "\n";
    }





}
