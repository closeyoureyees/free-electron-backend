package com.electron.handle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan({
        "com.electron.security",
        "com.electron.domain",
        "com.electron.handle",
        "com.electron.api"
})
@EntityScan(basePackages = {
        "com.electron.handle.entity"
})
@EnableJpaRepositories(basePackages =
        {
                "com.electron.handle.repository"
        }
)
@SpringBootApplication
public class FreeElectronBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FreeElectronBackendApplication.class, args);
    }

}
