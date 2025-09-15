package book.manager.dao.mapper;


import book.manager.dao.handler.BookStatusTypeHandler;
import book.manager.entity.Book;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface BookMapper {
    // 基本CRUD操作
    @Insert("INSERT INTO book(category_id, book_title, book_author, book_press, book_price, " +
            "book_publish_year, book_isbn, book_description, book_location, book_status) " +
            "VALUES(#{categoryId}, #{bookTitle}, #{bookAuthor}, #{bookPress}, #{bookPrice}, " +
            "#{bookPublishYear}, #{bookIsbn}, #{bookDescription}, #{bookLocation}, " +
            "#{bookStatus, typeHandler=BookStatusTypeHandler})")
    @Options(useGeneratedKeys = true, keyProperty = "bookId")
    int insertBook(Book book);

    @Update("UPDATE book SET " +
            "book_status=#{bookStatus, typeHandler=BookStatusTypeHandler}, " +
            "category_id=#{categoryId}, " +
            "book_title=#{bookTitle}, " +
            "book_author=#{bookAuthor}, " +
            "book_press=#{bookPress}, " +
            "book_price=#{bookPrice}, " +
            "book_publish_year=#{bookPublishYear}, " +
            "book_isbn=#{bookIsbn}, " +
            "book_description=#{bookDescription}, " +
            "book_location=#{bookLocation}, " +
            "cover_image=#{coverImage} " +  // 移除了book.前缀
            "WHERE book_id=#{bookId}")
    int updateBook(Book book);

    @Delete("DELETE FROM book WHERE book_id=#{bookId}")
    int deleteBook(Integer bookId);

    @Select("SELECT * FROM book WHERE book_id = #{id}")
    @Results(id = "bookResultMap", value = {
            @Result(property = "bookId", column = "book_id", id = true),
            @Result(property = "bookStatus", column = "book_status",
                    javaType = Book.Status.class,
                    typeHandler = BookStatusTypeHandler.class),
            @Result(property = "categoryId", column = "category_id"),
            @Result(property = "bookTitle", column = "book_title"),
            @Result(property = "bookAuthor", column = "book_author"),
            @Result(property = "bookPress", column = "book_press"),
            @Result(property = "bookPrice", column = "book_price"),
            @Result(property = "bookPublishYear", column = "book_publish_year"),
            @Result(property = "bookIsbn", column = "book_isbn"),
            @Result(property = "bookDescription", column = "book_description"),
            @Result(property = "bookLocation", column = "book_location"),
            @Result(property = "registerDate", column = "register_date"),
            @Result(property = "coverImage", column = "cover_image")
    })
    Book selectBookById(Integer id);

    // 条件查询
    @Select("SELECT * FROM book")
    @ResultMap("bookResultMap")
    List<Book> selectAllBooks();

    // 条件查询
    @Select("SELECT * FROM book WHERE book_title LIKE CONCAT('%', #{title}, '%')")
    @ResultMap("bookResultMap")
    List<Book> selectBooksByTitle(String title);

    @Select("SELECT * FROM book WHERE book_author=#{author}")
    @ResultMap("bookResultMap")
    List<Book> selectBooksByAuthor(String author);

    @Select("SELECT * FROM book WHERE category_id=#{categoryId}")
    @ResultMap("bookResultMap")
    List<Book> selectBooksByCategory(Integer categoryId);

    @Select("SELECT * FROM book WHERE book_status=#{status}")
    @ResultMap("bookResultMap")
    List<Book> selectBooksByStatus(String status);

    // 分页查询
    @Select("SELECT * FROM book LIMIT #{offset}, #{pageSize}")
    @ResultMap("bookResultMap")
    List<Book> selectBooksByPage(@Param("offset") int offset, @Param("pageSize") int pageSize);

    // 统计
    @Select("SELECT COUNT(*) FROM book")
    int countAllBooks();

    @Select("SELECT COUNT(*) FROM book WHERE book_status=#{status}")
    int countBooksByStatus(String status);

    // 更新图书状态
    @Update("UPDATE book SET book_status=#{status} WHERE book_id=#{bookId}")
    int updateBookStatus(@Param("bookId") Integer bookId, @Param("status") String status);

    // 关联查询(图书+分类信息)
    @Select("SELECT b.*, c.category_name, c.loan_period FROM book b LEFT JOIN category c ON b.category_id = c.category_id WHERE b.book_id=#{bookId}")
    @Results({
            @Result(property = "bookId", column = "book_id"),
            @Result(property = "category.categoryId", column = "category_id"),
            @Result(property = "category.categoryName", column = "category_name"),
            @Result(property = "category.loanPeriod", column = "loan_period")
    })
    Book selectBookWithCategory(Integer bookId);
}