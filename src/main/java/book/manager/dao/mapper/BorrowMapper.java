package book.manager.dao.mapper;

import book.manager.entity.Book;
import book.manager.entity.Borrow;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

public interface BorrowMapper {
    // 借书操作
    @Insert("INSERT INTO borrow(stu_id, book_id, borrow_date, due_date, operator) " +
            "VALUES(#{stuId}, #{bookId}, #{borrowDate}, #{dueDate}, #{operator})")
    int insertBorrowRecord(Borrow borrow);

    // 还书操作
    @Update("UPDATE borrow SET return_date=#{returnDate} WHERE borrow_id=#{borrowId}")
    int updateReturnDate(@Param("borrowId") String borrowId, @Param("returnDate") LocalDateTime returnDate);

    // 续借操作
    @Update("UPDATE borrow SET due_date=#{newDueDate}, renew_count=renew_count+1 WHERE borrow_id=#{borrowId}")
    int renewBook(@Param("borrowId") Integer borrowId, @Param("newDueDate") LocalDateTime newDueDate);

    // 查询借阅记录
    @Select("SELECT * FROM borrow WHERE borrow_id=#{borrowId}")
    Borrow selectBorrowRecordById(Integer borrowId);

    @Select("SELECT * FROM borrow WHERE stu_id=#{stuId}")
    List<Borrow> selectBorrowRecordsByStudent(String stuId);

    @Select("SELECT * FROM borrow WHERE book_id=#{bookId}")
    List<Borrow> selectBorrowRecordsByBook(Integer bookId);

    // 查询当前借阅中的图书
    @Select("SELECT * FROM borrow WHERE book_id=#{bookId} AND return_date IS NULL")
    Borrow selectCurrentBorrowByBook(Integer bookId);

    // 查询学生的当前借阅
    @Select("SELECT * FROM borrow WHERE stu_id=#{stuId} AND return_date IS NULL")
    List<Borrow> selectCurrentBorrowsByStudent(String stuId);

    // 查询逾期未还的记录
    @Select("SELECT * FROM borrow WHERE return_date IS NULL AND due_date < NOW()")
    List<Borrow> selectOverdueRecords();

    // 关联查询(借阅记录+学生+图书信息)
    @Select("SELECT b.*, s.stu_name, s.stu_class, bk.book_title, bk.book_author " +
            "FROM borrow b " +
            "LEFT JOIN student s ON b.stu_id = s.stu_id " +
            "LEFT JOIN book bk ON b.book_id = bk.book_id " +
            "WHERE b.borrow_id=#{borrowId}")
    @Results({
            @Result(property = "borrowId", column = "borrow_id"),
            @Result(property = "student.stuId", column = "stu_id"),
            @Result(property = "student.stuName", column = "stu_name"),
            @Result(property = "student.stuClass", column = "stu_class"),
            @Result(property = "book.bookId", column = "book_id"),
            @Result(property = "book.bookTitle", column = "book_title"),
            @Result(property = "book.bookAuthor", column = "book_author")
    })
    Borrow selectBorrowDetail(Integer borrowId);

    @Select("SELECT b.*, s.stu_name, s.stu_class, bk.book_title, bk.book_author " +
            "FROM borrow b " +
            "LEFT JOIN student s ON b.stu_id = s.stu_id " +
            "LEFT JOIN book bk ON b.book_id = bk.book_id ")
    @Results({
            @Result(property = "borrowId", column = "borrow_id"),
            @Result(property = "student.stuId", column = "stu_id"),
            @Result(property = "student.stuName", column = "stu_name"),
            @Result(property = "student.stuClass", column = "stu_class"),
            @Result(property = "book.bookId", column = "book_id"),
            @Result(property = "book.bookTitle", column = "book_title"),
            @Result(property = "book.bookAuthor", column = "book_author")
    })
    List<Borrow> selectAllBorrowDetail();

    // 查询未还的记录
    @Select("SELECT " +
            "b.borrow_id,b.borrow_date, b.return_date, " +
            "s.stu_id, s.stu_name, " +
            "bk.book_isbn, bk.book_title " +
            "FROM borrow b " +
            "LEFT JOIN student s ON b.stu_id = s.stu_id " +
            "LEFT JOIN book bk ON b.book_id = bk.book_id " +
            "WHERE b.return_date IS NULL " +
            "ORDER BY b.borrow_date DESC")  // 添加排序
    @Results({
            @Result(property = "borrowId", column = "borrow_id", id = true),
            @Result(property = "borrowDate", column = "borrow_date"),
            @Result(property = "returnDate", column = "return_date"),
            @Result(property = "student.stuId", column = "stu_id"),
            @Result(property = "student.stuName", column = "stu_name"),
            @Result(property = "book.bookIsbn", column = "book_isbn"),
            @Result(property = "book.bookTitle", column = "book_title"),
    })
    List<Borrow> selectUnreturnedRecords();
}