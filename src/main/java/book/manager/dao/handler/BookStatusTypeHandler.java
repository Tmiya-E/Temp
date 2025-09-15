package book.manager.dao.handler;

import book.manager.entity.Book;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookStatusTypeHandler extends BaseTypeHandler<Book.Status> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i,
                                    Book.Status status, JdbcType jdbcType) throws SQLException {
        // 将枚举值存储为数据库中的字符串
        ps.setString(i, status.getChineseName());
    }

    @Override
    public Book.Status getNullableResult(ResultSet rs, String columnName) throws SQLException {
        // 从结果集中按列名获取值并转换为枚举
        String chineseName = rs.getString(columnName);
        return chineseName == null ? null : Book.Status.fromChineseName(chineseName);
    }

    @Override
    public Book.Status getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        // 从结果集中按列索引获取值并转换为枚举
        String chineseName = rs.getString(columnIndex);
        return chineseName == null ? null : Book.Status.fromChineseName(chineseName);
    }

    @Override
    public Book.Status getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        // 从存储过程中获取值并转换为枚举
        String chineseName = cs.getString(columnIndex);
        return chineseName == null ? null : Book.Status.fromChineseName(chineseName);
    }
}