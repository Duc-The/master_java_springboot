package master_backend.has_spring;

import org.springframework.stereotype.Component;

@Component
public class ToPho {
    // tips: khai báo final để đảm bảo nguyên tắc bất biến (Best practice trong Spring)
    // Interface kết hợp với DI (Đây chính là chữ D - Dependency Inversion trong nguyên lí SOLID
    private final BanhPho banhPho;
//    private final ThitBo thitBo;
    private final Thit thit;

    public ToPho(BanhPho banhPho, Thit thit) {
        this.banhPho = banhPho;
        this.thit = thit;
    }


//    public ToPho(BanhPho banhPho, ThitBo thitBo) {
//        this.banhPho = banhPho;
//        this.thitBo = thitBo;
//    }

    public void phucVu() {
        System.out.println("Phuc vu pho gom: " + banhPho.layBanhPho() + " va " + thit.layThit()) ;
    }
}
