package master_backend.has_spring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// Đánh dấu @Component để Spring biết đây là nguyên liệu cần quản lý (Tạo bean)
@Component
@Primary
public class ThitBo implements Thit{
    public String layThitBo() {
        return "50g thit bo tuoi";
    }

    @Override
    public String layThit() {
        return "50g thit bo tuoi";
    }
}
