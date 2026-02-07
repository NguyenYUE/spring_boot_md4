package com.ute.kiosk_ui.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    // 1) Tài khoản cố định (in-memory)
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails admin = User.withUsername("cuonglt@hcmute.edu.vn")
                // {noop} nghĩa là KHÔNG mã hoá, dùng plain text (đơn giản nhất)
                .password("{noop}Indruino@2024")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }

    // 2) Rule bảo vệ API + cho phép iframe popup
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Nếu bạn gọi API từ Vite sau này
                .cors(Customizer.withDefaults())

                // REST API thường tắt CSRF cho dễ (vì không dùng cookie form)
                .csrf(csrf -> csrf.disable())

                // ✅ CHO PHÉP NHÚNG IFRAME (popup từ Vite 5173)
                // Nếu không có đoạn này, Chrome sẽ báo "localhost đã từ chối kết nối"
                .headers(headers -> headers
                        // Tắt X-Frame-Options (Spring Security hay set DENY/SAMEORIGIN)
                        .frameOptions(frame -> frame.disable())
                        // CSP cho phép trang được nhúng từ localhost:5173
                        .contentSecurityPolicy(csp -> csp
                                .policyDirectives("frame-ancestors 'self' http://localhost:5173;")
                        )
                )

                .authorizeHttpRequests(auth -> auth
                        // ✅ Cho phép GET xem dữ liệu (không cần login)
                        .requestMatchers(HttpMethod.GET, "/api/products/**", "/api/members/**").permitAll()

                        // 🔒 Các thao tác sửa/xoá/thêm yêu cầu login
                        .requestMatchers(HttpMethod.POST, "/api/products/**", "/api/members/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/products/**", "/api/members/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/products/**", "/api/members/**").hasRole("ADMIN")

                        // Các route khác (ví dụ /san-pham) cho phép truy cập bình thường
                        .anyRequest().permitAll()
                )

                // Dùng Basic Auth
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // 3) CORS (để Vite gọi API được)
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // Cho phép origin Vite
        config.setAllowedOrigins(List.of("http://localhost:5173"));

        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));

        // Basic Auth qua header Authorization => nên cho phép header này rõ ràng cũng tốt
        // (setAllowedHeaders("*") đã ok, nhưng mình để note để bạn nhớ)
        // config.setAllowedHeaders(List.of("Authorization", "Content-Type"));

        config.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
