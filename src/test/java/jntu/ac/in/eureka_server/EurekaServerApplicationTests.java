package jntu.ac.in.eureka_server;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EurekaServerApplicationTests {

	@Test
	void contextLoads() {
	}

    @Test
    void mainMethodTest() {
        EurekaServerApplication.main(new String[]{});
    }

}
