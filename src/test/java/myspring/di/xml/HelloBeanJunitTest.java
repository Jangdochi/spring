package myspring.di.xml;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class HelloBeanJunitTest {
	ApplicationContext context;
	
	@BeforeEach
	void init() {
		//container 객체생성
		context = new GenericXmlApplicationContext("classpath:hello-bean.xml");		
	}
	
	//constructor injection 테스트 메서드
	@Test
	void hellobeancons() {
		Hello hello = context.getBean("helloc",Hello.class);
		assertEquals("Hello 생성자", hello.sayHello());
		hello.print();
	}
	
	
	//setter injection 테스트 메서드
	@Test @Disabled
	void hellobeansetter() {
		Hello hellobyid = (Hello)context.getBean("hello");
		Hello hellobyType = context.getBean("hello",Hello.class);
		
		System.out.println(hellobyid == hellobyType);
		
		assertSame(hellobyid, hellobyType);
		
		assertEquals("Hello 스프링", hellobyType.sayHello());
		
		hellobyType.print();
		
		Printer strPrinter = context.getBean("strPrinter", Printer.class);
		
		assertEquals("Hello 스프링", strPrinter.toString());
		
		
		
		
		
	}
}
