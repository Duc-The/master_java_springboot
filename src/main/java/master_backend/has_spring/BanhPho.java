package master_backend.has_spring;

import org.springframework.stereotype.Component;

// Đánh dấu @Component để Spring biết đây là nguyên liệu cần quản lý (Tạo bean)
@Component
public class BanhPho {
    public String layBanhPho() {
        return "100g Banh pho tuoi";
    }
}
