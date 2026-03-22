public class EBook extends Book {
    private double fileSize;

    public EBook(int id, String author, String title, int year, double fileSize) {
        super(id, title, author, year);
        this.fileSize = fileSize;
    }

    @Override
    public String getInfo() {
        return ("(Электронная книга) \n " + "Айди: " + getId() + "\n" + "Автор: " + getAuthor() + "\n" + "Название: " + getTitle() + "\n" + "Год выпуска: " + getYear() + "\n" + "Размер файла: " + fileSize + "\n");
    }

}
