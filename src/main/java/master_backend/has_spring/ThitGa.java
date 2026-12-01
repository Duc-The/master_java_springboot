package master_backend.has_spring;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class ThitGa implements Thit{
    public String layThitGa() {
        return "50g thit ga tuoi";
    }

    @Override
    public String layThit() {
        return "50g thit ga tuoi";
    }
}
