package FSAD.FSAD_skill5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        //System.out.println("Hello World!");
    	ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
    	Student p=(Student) context.getBean(Student.class);
    	System.out.println(p);
    }
}
