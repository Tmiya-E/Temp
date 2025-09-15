package book.manager.dao.mapper;

import book.manager.dao.handler.StudentGenderTypeHandler;
import book.manager.entity.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface StudentMapper {
    // 基本CRUD操作
    @Insert("INSERT INTO student(stu_id, stu_name, stu_gender, stu_grade, stu_class, stu_contact) " +
            "VALUES(#{stuId}, #{stuName}, " +
            "#{stuGender, typeHandler=StudentGenderTypeHandler}, " +
            "#{stuGrade}, #{stuClass}, #{stuContact})")
    int insertStudent(Student student);

    @Update("UPDATE student SET " +
            "stu_name = #{stuName}, " +
            "stu_gender = #{stuGender, typeHandler=StudentGenderTypeHandler}, " +
            "stu_grade = #{stuGrade}, " +
            "stu_class = #{stuClass}, " +
            "stu_contact = #{stuContact} " +
            "WHERE stu_id = #{stuId}")
    int updateStudent(Student student);

    @Delete("DELETE FROM student WHERE stu_id=#{stuId}")
    int deleteStudent(String stuId);

    @Select("SELECT * FROM student WHERE stu_id=#{stuId}")
    @Results(id = "studentResultMap", value = {
            @Result(property = "stuId", column = "stu_id", id = true),
            @Result(property = "stuName", column = "stu_name"),
            @Result(property = "stuGender", column = "stu_gender",
                    javaType = Student.Gender.class,
                    typeHandler = StudentGenderTypeHandler.class),
            @Result(property = "stuGrade", column = "stu_grade"),
            @Result(property = "stuClass", column = "stu_class"),
            @Result(property = "stuContact", column = "stu_contact")
    })
    Student selectStudentById(String stuId);

    // 条件查询
    @Select("SELECT * FROM student WHERE stu_name LIKE CONCAT('%',#{name},'%')")
    @ResultMap("studentResultMap")
    List<Student> selectStudentsByName(String name);

    @Select("SELECT * FROM student WHERE stu_grade=#{grade}")
    @ResultMap("studentResultMap")
    List<Student> selectStudentsByGrade(Integer grade);

    @Select("SELECT * FROM student WHERE stu_class=#{class}")
    @ResultMap("studentResultMap")
    List<Student> selectStudentsByClass(String clazz);

    @Select("SELECT * FROM student")
    @ResultMap("studentResultMap")
    List<Student> selectAllStudents();

    @Select("SELECT * FROM student WHERE stu_gender=#{gender}")
    @ResultMap("studentResultMap")
    List<Student> selectStudentsByGender(String gender);

    // 分页查询
    @Select("SELECT * FROM student LIMIT #{offset}, #{pageSize}")
    @ResultMap("studentResultMap")
    List<Student> selectStudentsByPage(@Param("offset") int offset, @Param("pageSize") int pageSize);

    @Select("SELECT COUNT(*) FROM student")
    int countAllStudents();
}