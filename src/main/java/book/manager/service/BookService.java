package book.manager.service;

import book.manager.entity.Book;
import book.manager.entity.Borrow;
import book.manager.entity.Student;

import java.math.BigDecimal;
import java.util.List;

public interface BookService {
    List<Borrow> selectAllUnreturnedBorrowDetail();
    List<Book> selectAllBookAtAvailable();
    void returnBook(String borrowId);
    List<Student> selectAllStudent();
    void insertBorrow(String sid, int bid, String operator);
    List<Book> getBookList();
    void deleteBookById(Integer id);
    void insertBook(String title, BigDecimal price, String description);
    int countAllBooks();
    int countAllStudents();
}
