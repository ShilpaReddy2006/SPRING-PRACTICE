package Spring.Firstprog;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.ApplicationContext;

public class App implements Vehicle 
{
    public static void main( String[] args ) {
    	ApplicationContext context=new ClassPathXmlApplicationContext("springfirst.xml");
    	Vehicle v=(Vehicle)context.getBean("Vehicle");
    	v.drive();
    
}
}
