package book.manager.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Data
public class Borrow {
    /**
     * 借阅ID
     */
    private Integer borrowId;

    /**
     * 学号
     */
    private String stuId;

    /**
     * 学生信息（关联查询时使用）
     */
    private Student student;

    /**
     * 图书ID
     */
    private Integer bookId;

    /**
     * 图书信息（关联查询时使用）
     */
    private Book book;

    /**
     * 借阅时间
     */
    private LocalDateTime borrowDate;

    /**
     * 应还日期
     */
    private LocalDateTime dueDate;

    /**
     * 实际归还日期
     */
    private LocalDateTime returnDate;

    /**
     * 续借次数
     */
    private Integer renewCount = 0;

    /**
     * 操作员
     */
    private String operator;

    /**
     * 逾期罚款金额
     */
    private BigDecimal fineAmount = BigDecimal.ZERO;

    /**
     * 罚款是否已缴纳
     */
    private Boolean finePaid = false;

    // 业务方法
    public boolean isOverdue() {
        return Objects.requireNonNullElseGet(returnDate, LocalDateTime::now).isAfter(dueDate);
    }

    public long getOverdueDays() {
        LocalDateTime endDate = returnDate != null ? returnDate : LocalDateTime.now();
        if (endDate.isAfter(dueDate)) {
            return java.time.Duration.between(dueDate, endDate).toDays();
        }
        return 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Borrow borrow)) return false;
        return Objects.equals(borrowId, borrow.borrowId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(borrowId);
    }
}