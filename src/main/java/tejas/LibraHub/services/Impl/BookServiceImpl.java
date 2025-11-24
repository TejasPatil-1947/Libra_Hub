package tejas.LibraHub.services.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tejas.LibraHub.entities.Books;
import tejas.LibraHub.entities.User;
import tejas.LibraHub.repositories.BookRepository;
import tejas.LibraHub.repositories.UserRepository;
import tejas.LibraHub.services.BookService;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;


    @Autowired
    private UserRepository userRepository;

    @Override
    public Books saveBook(Long userId, Books books) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        books.setUser(user);
        return bookRepository.save(books);
    }

    @Override
    public Books updateBook(Long bookId,Books books) {
        Books book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("book not found with id: " + bookId));
        book.setName(books.getName());
        book.setAuthor(books.getAuthor());
        book.setPrice(books.getPrice());
        book.setCategory(books.getCategory());

        return bookRepository.save(book);
    }

    @Override
    public List<Books> findAllBooks() {
        return bookRepository.findAll();
    }
}
