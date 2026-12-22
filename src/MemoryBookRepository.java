import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MemoryBookRepository implements BookRepository{
    private List<Book> books = new ArrayList<>();
    @Override
    public void save(Book book) {
        books.add(book);
    }

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public List<Book> findByTitle(String title) {
        List<Book> result = new ArrayList<>();
        return books.stream()
                .filter(book -> title.equals(book.getTitle()))
                .toList();
    }

    @Override
    public List<Book> findByAuthor(String author){
        List<Book> result = new ArrayList<>();
        return books.stream()
                .filter(book -> author.equals(book.getAuthor()))
                .toList();
    }

    @Override
    public void delete(String title){
        books.removeIf(book -> title.equals(book.getTitle()));
    }

    @Override
    public Optional<Book> findOneByTitle(String title) {
        return books.stream()
                .filter(book -> title.equals(book.getTitle()))
                .findFirst();
    }
}
