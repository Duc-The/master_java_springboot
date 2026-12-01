package master_backend;

import master_backend.has_spring.ToPho;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MasterBackendApplication implements CommandLineRunner {

    private final ToPho toPho;

    public MasterBackendApplication(ToPho toPho) {
        this.toPho = toPho;
    }


    public static void main(String[] args) {
        SpringApplication.run(MasterBackendApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        toPho.phucVu();
    }
}
