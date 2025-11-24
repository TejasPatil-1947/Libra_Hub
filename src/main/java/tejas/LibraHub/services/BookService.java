package tejas.LibraHub.services;

import tejas.LibraHub.entities.Books;

import java.util.List;

public interface BookService {

    Books saveBook(Long userId,Books books);

    Books updateBook(Long bookId,Books books);

    List<Books> findAllBooks();
}
