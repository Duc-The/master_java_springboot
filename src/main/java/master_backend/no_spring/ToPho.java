package master_backend.no_spring;

public class ToPho {
    private BanhPho banhPho;
    private ThitBo thitBo;

    public ToPho() {
        // Vấn đề: Tightly Couple là bị trói chặt vào nhau ==> Cực khì khó bảo trí code.
        // Giải quyết vấn đề này ==> Spring sẽ sử dụng IoC (Inversion Of Control) Đảo ngược quyền điều khiển.
        // Giao toàn quyền cho một ông chủ nhà hàng hoặc chủ nhà ==> Spring Container.(Quản lý Bean)
        // Thì các bạn muốn nó giao nguyên liệu để làm tô phở thì nó sẽ dùng DI (Tiêm sự phụ thuộc) dependency injection
        this.banhPho = new BanhPho();
        this.thitBo = new ThitBo();
    }

    public void phucVu() {
        System.out.println("Phuc vu pho gom: " + banhPho.layBanhPho() + " va " + thitBo.layThitBo()) ;
    }
}
