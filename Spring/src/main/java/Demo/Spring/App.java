package Demo.Spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context=new ClassPathXmlApplicationContext("Spring.xml");
    	//Laptop obj=(Laptop)context.getBean("lap");
    	//Dev obj=(Dev)context.getBean("dev1");//created 2 objects for Dev class dev,dev1
    	Dev obj=(Dev)context.getBean("dev");
        obj.build();
    }
}
