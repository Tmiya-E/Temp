package book.manager.service.impl;

import book.manager.dao.mapper.BookMapper;
import book.manager.dao.mapper.BorrowMapper;
import book.manager.dao.mapper.StudentMapper;
import book.manager.entity.Book;
import book.manager.entity.Borrow;
import book.manager.entity.Student;
import book.manager.service.BookService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Resource
    BookMapper bookMapper;

    @Resource
    BorrowMapper borrowMapper;

    @Resource
    StudentMapper studentMapper;

    @Override
    public List<Borrow> selectAllUnreturnedBorrowDetail() {
        return borrowMapper.selectUnreturnedRecords();
    }

    @Override
    public List<Book> selectAllBookAtAvailable() {
        return bookMapper.selectBooksByStatus("可借");
    }

    @Override
    public void returnBook(String borrowId) {
        borrowMapper.updateReturnDate(borrowId, LocalDateTime.now());
    }

    @Override
    public List<Student> selectAllStudent() {
        return studentMapper.selectAllStudents();
    }

    @Override
    public void insertBorrow(String sid, int bid, String operator) {
        Borrow borrow = new Borrow();
        borrow.setBookId(bid);
        borrow.setOperator(operator);
        borrow.setBorrowDate(LocalDateTime.now());
        borrow.setStuId(sid);
        borrowMapper.insertBorrowRecord(borrow);
    }

    @Override
    public List<Book> getBookList() {
        return bookMapper.selectAllBooks();
    }

    @Override
    public void deleteBookById(Integer id) {
        bookMapper.deleteBook(id);
    }

    @Override
    public void insertBook(String title, BigDecimal price, String description) {
        Book book = new Book();
        book.setBookTitle(title);
        book.setBookDescription(description);
        book.setBookPrice(price);
        bookMapper.insertBook(book);
    }

    @Override
    public int countAllBooks() {
        return bookMapper.countAllBooks();
    }

    @Override
    public int countAllStudents() {
        return studentMapper.countAllStudents();
    }
}
