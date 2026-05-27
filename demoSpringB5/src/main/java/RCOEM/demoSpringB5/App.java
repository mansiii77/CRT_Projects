package RCOEM.demoSpringB5;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context= new ClassPathXmlApplicationContext("RCOEM/demoSpringB5/Autoconfig.xml");

        	

        		Emp el =context.getBean("emp1", Emp.class);

        		

        		System.out.println(el);
    }
}

