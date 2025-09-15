package book.manager.entity;

import lombok.Data;

import java.util.Objects;

@Data
public class Category {
    /**
     * 分类ID
     */
    private Integer categoryId;

    /**
     * 分类名称
     */
    private String categoryName;

    /**
     * 分类描述
     */
    private String description;

    /**
     * 默认借阅期限(天)
     */
    private Integer loanPeriod = 30;

    /**
     * 最大续借次数
     */
    private Integer maxRenew = 1;

    /**
     * 每日逾期罚款(元)
     */
    private Double dailyFine = 0.50;

    // 避免Lombok生成的equals/hashCode导致问题
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Category category)) return false;
        return Objects.equals(categoryId, category.categoryId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(categoryId);
    }
}