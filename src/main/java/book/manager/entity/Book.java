package book.manager.entity;

import lombok.Data;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Data
@Accessors(chain = true)
public class Book {

    public Book(){}

    public Book(String bookTitle, String bookAuthor, String bookPress, BigDecimal bookPrice, Integer bookPublishYear, String bookIsbn, String bookDescription, String bookLocation) {
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookPress = bookPress;
        this.bookPrice = bookPrice;
        this.bookPublishYear = bookPublishYear;
        this.bookIsbn = bookIsbn;
        this.bookDescription = bookDescription;
        this.bookLocation = bookLocation;
    }

    public Book(Status status, Integer categoryId, String title) {
        this.bookTitle = title;
        this.bookStatus = status;
        this.categoryId = categoryId;
    }

    /**
     * 图书状态枚举
     */
    @Getter
    public enum Status {
        AVAILABLE("可借"),
        BORROWED("已借出"),
        UNDER_REPAIR("维修中"),
        REMOVED("已下架");

        private final String chineseName;

        Status(String chineseName) {
            this.chineseName = chineseName;
        }

        // 从中文名称转换为枚举
        public static Status fromChineseName(String chineseName) {
            for (Status status : values()) {
                if (status.chineseName.equals(chineseName)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("未知状态: " + chineseName);
        }
    }

    /**
     * 图书ID
     */
    private Integer bookId;

    /**
     * 图书状态
     */
    private Status bookStatus = Status.AVAILABLE;

    /**
     * 分类ID
     */
    private Integer categoryId;

    /**
     * 分类信息（关联查询时使用）
     */
    private Category category;

    /**
     * 书名
     */
    private String bookTitle;

    /**
     * 作者
     */
    private String bookAuthor;

    /**
     * 出版社
     */
    private String bookPress;

    /**
     * 价格
     */
    private BigDecimal bookPrice;

    /**
     * 出版年份
     */
    private Integer bookPublishYear;

    /**
     * ISBN号
     */
    private String bookIsbn;

    /**
     * 简介
     */
    private String bookDescription;

    /**
     * 存放位置
     */
    private String bookLocation;

    /**
     * 入库日期
     */
    private LocalDate registerDate;

    /**
     * 封面图片路径
     */
    private String coverImage;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(bookId, book.bookId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId);
    }
}
