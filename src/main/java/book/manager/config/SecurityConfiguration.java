package book.manager.config;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;

import javax.sql.DataSource;
import java.io.IOException;

@EnableWebSecurity
@Configuration
public class SecurityConfiguration {

//    @PostConstruct
//    public void init() {
//        SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
//    }
//
//    // 假设这些依赖已经通过 @Autowired 注入
//    // @Autowired UserMapper mapper;
//    // @Autowired UserAuthService service;
//
    @Bean
    public PersistentTokenRepository jdbcRepository(DataSource dataSource) {
        JdbcTokenRepositoryImpl repository = new JdbcTokenRepositoryImpl();
        repository.setDataSource(dataSource);
        repository.setCreateTableOnStartup(Boolean.FALSE);
        return repository;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   PersistentTokenRepository repository) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/static/**").permitAll()
                        .anyRequest().hasAnyRole("user", "admin")
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/doLogin")
                        .defaultSuccessUrl("/")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/doLogout")
                        .logoutSuccessUrl("/login")
                        .permitAll()
                )
                .rememberMe(remember -> remember
                        .rememberMeParameter("remember")
                        .tokenValiditySeconds(60 * 60 * 24 * 7)
                        .tokenRepository(repository)
                )
                .csrf(AbstractHttpConfigurer::disable)
                .build();
    }
//
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
//        return configuration.getAuthenticationManager();
//    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public AuthenticationSuccessHandler authenticationSuccessHandler() {
//        return new AuthenticationSuccessHandler() {
//            // 这里需要注入你的 mapper
//            // private final UserMapper mapper;
//
//            // @Autowired
//            // public CustomSuccessHandler(UserMapper mapper) {
//            //     this.mapper = mapper;
//            // }
//
//            @Override
//            public void onAuthenticationSuccess(HttpServletRequest request,
//                                                HttpServletResponse response,
//                                                Authentication authentication) throws IOException, ServletException {
//                HttpSession session = request.getSession();
//                // AuthUser user = mapper.getPasswordByUsername(authentication.getName());
//                // session.setAttribute("user", user);
//
//                // 模拟用户对象设置
//                session.setAttribute("user", authentication.getName());
//
//                if (authentication.getAuthorities().stream()
//                        .anyMatch(a -> a.getAuthority().equals("ROLE_admin"))) {
//                    response.sendRedirect("/bookmanager/page/admin/index");
//                } else {
//                    response.sendRedirect("/bookmanager/page/user/index");
//                }
//            }
//        };
//    }
//
//     //如果需要配置 AuthenticationManagerBuilder
////     @Autowired
////     public void configureGlobal(AuthenticationManagerBuilder auth, UserAuthService service) throws Exception {
////         auth.userDetailsService(service).passwordEncoder(passwordEncoder());
////     }
}