package componentScanAnnotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext("componentScanAnnotation");

        Employee employee =  context.getBean("employee" , Employee.class);//option two without (employee// )
        System.out.println(employee);

    }
}
