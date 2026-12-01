package master_backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MasterBackendApplication implements CommandLineRunner {




    public static void main(String[] args) {
        SpringApplication.run(MasterBackendApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Spring Container (ApplicationContext): Chính là cái kho lưu trữ và điều hành của nhà hàng.
        // Khi nhà hàng mở app (Start App)
        // Ông chủ Spring sẽ quét một lượt danh sách và tự tay chuẩn bị các đồ dùng cần thiết rồi cất vào kho.

        // Bean: Chính là nhưng dụng cụ / nguyên liệu đã được ông chủ chuẩn bị sẵn và dán nhãn.
        // Một khi đã nằm trong kho này. Spring sẽ chịu trách nhiệm nuôi sống và vứt bỏ chúng khi cần.



    }
}
