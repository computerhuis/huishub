package org.codeberg.computerhuis.portaal;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.modulith.Modulithic;

@Slf4j
@Modulithic
@SpringBootApplication
public class Application {

    static void main(final String... args) {
        SpringApplication.run(Application.class, args);
    }
}
