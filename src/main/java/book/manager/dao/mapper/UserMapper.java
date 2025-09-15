package book.manager.dao.mapper;

import book.manager.entity.Account;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.security.core.userdetails.User;

public interface UserMapper {
    @Select("SELECT * FROM user WHERE username = #{username}")
    Account findUserByName(String username);
}
