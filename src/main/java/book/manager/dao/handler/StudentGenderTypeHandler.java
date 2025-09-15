package book.manager.dao.handler;

import book.manager.entity.Student;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentGenderTypeHandler extends BaseTypeHandler<Student.Gender> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i,
                                    Student.Gender gender, JdbcType jdbcType) throws SQLException {
        // 将枚举值存储为数据库中的中文描述
        ps.setString(i, gender.getDescription());
    }

    @Override
    public Student.Gender getNullableResult(ResultSet rs, String columnName) throws SQLException {
        // 从结果集中按列名获取值并转换为枚举
        String description = rs.getString(columnName);
        return convertToGender(description);
    }

    @Override
    public Student.Gender getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        // 从结果集中按列索引获取值并转换为枚举
        String description = rs.getString(columnIndex);
        return convertToGender(description);
    }

    @Override
    public Student.Gender getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        // 从存储过程中获取值并转换为枚举
        String description = cs.getString(columnIndex);
        return convertToGender(description);
    }

    private Student.Gender convertToGender(String description) {
        if (description == null) {
            return null;
        }

        for (Student.Gender gender : Student.Gender.values()) {
            if (gender.getDescription().equals(description)) {
                return gender;
            }
        }
        throw new IllegalArgumentException("未知的性别描述: " + description);
    }
}
