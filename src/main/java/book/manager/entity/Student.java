package book.manager.entity;

import lombok.Data;
import lombok.Getter;

import java.util.Objects;

@Data
public class Student {

    public Student() {}

    public Student(String id, String name) {
        this.stuId = id;
        this.stuName = name;
    }

    /**
     * 性别枚举
     */
    @Getter
    public enum Gender {
        MALE("男"),
        FEMALE("女");

        private final String description;

        Gender(String description) {
            this.description = description;
        }

//        public String getDescription() {
//            return description;
//        }
//
//        public static Gender fromDescription(String description) {
//            for (Gender gender : values()) {
//                if (gender.description.equals(description)) {
//                    return gender;
//                }
//            }
//            throw new IllegalArgumentException("未知的性别描述: " + description);
//        }
    }

    /**
     * 学号
     */
    private String stuId;

    /**
     * 姓名
     */
    private String stuName;

    /**
     * 性别
     */
    private Gender stuGender = Gender.MALE;

    /**
     * 年级(第几届)
     */
    private Integer stuGrade;

    /**
     * 班级
     */
    private String stuClass;

    /**
     * 联系方式
     */
    private String stuContact;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student student)) return false;
        return Objects.equals(stuId, student.stuId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stuId);
    }
}