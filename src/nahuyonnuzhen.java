import java.util.List;

public interface nahuyonnuzhen {

    boolean addBook(Book book);
    boolean removeBook(int id);
    List<Book> findBookByTitle(String title);
    void listAllBooks();

}
