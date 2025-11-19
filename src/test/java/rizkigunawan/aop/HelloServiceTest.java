package rizkigunawan.aop;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import rizkigunawan.aop.service.HelloService;

@SpringBootTest
public class HelloServiceTest {
    
    @Autowired
    private HelloService helloService;

    @Test
    void helloServiceSuccess() {
        Assertions.assertEquals("Hello Rizki", helloService.hello("Rizki"));
        Assertions.assertEquals("Hello Rizki Gunawan", helloService.hello("Rizki", "Gunawan"));
        Assertions.assertEquals("Bye Rizki", helloService.bye("Rizki"));
        Assertions.assertDoesNotThrow(() -> {
            helloService.test();
        });
    }

}
