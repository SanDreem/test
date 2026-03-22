import java.util.List;
import java.util.ArrayList;

public class EbatelKnig implements nahuyonnuzhen {

    private List<Book> books = new ArrayList<>();

    @Override
    public boolean addBook(Book book) {
        for(int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == book.getId()) {
                System.out.println("ID " + book.getId() + " уже занят.");
                return false;
            }
        }
        books.add(book);
        return true;
    }

    @Override
    public boolean removeBook(int id) {
        for(int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Book> findBookByTitle(String title) {
        List<Book> found = new ArrayList<>();
        for(int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getTitle().equals(title)) {
                found.add(b);
            }
        }
        return found;
    }

    @Override
    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\nБиблиотека пуста.");
        } else {
            for(int i = 0; i < books.size(); i++) {
                System.out.println(books.get(i));
            }
        }
    }

}
