import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {

    @Test
    @DisplayName("测试示例")  //自定义测试名称
    //@RepeatedTest(3)  //自动执行多次测试
    public void passwordTest(){
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = ""; // 你的明文密码
        String encodedPassword = encoder.encode(rawPassword);
        System.out.println("明文密码: " + rawPassword);
        System.out.println("加密后: " + encodedPassword);

    }

}
