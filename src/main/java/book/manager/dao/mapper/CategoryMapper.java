package book.manager.dao.mapper;

import book.manager.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface CategoryMapper {
    @Insert("INSERT INTO category(category_name, description, loan_period, max_renew, daily_fine) " +
            "VALUES(#{categoryName}, #{description}, #{loanPeriod}, #{maxRenew}, #{dailyFine})")
    @Options(useGeneratedKeys = true, keyProperty = "categoryId")
    int insertCategory(Category category);

    @Update("UPDATE category SET category_name=#{categoryName}, description=#{description}, " +
            "loan_period=#{loanPeriod}, max_renew=#{maxRenew}, daily_fine=#{dailyFine} " +
            "WHERE category_id=#{categoryId}")
    int updateCategory(Category category);

    @Delete("DELETE FROM category WHERE category_id=#{categoryId}")
    int deleteCategory(Integer categoryId);

    @Select("SELECT * FROM category WHERE category_id=#{categoryId}")
    Category selectCategoryById(Integer categoryId);

    @Select("SELECT * FROM category")
    List<Category> selectAllCategories();

    @Select("SELECT * FROM category WHERE category_name LIKE CONCAT('%',#{name},'%')")
    List<Category> selectCategoriesByName(String name);
}