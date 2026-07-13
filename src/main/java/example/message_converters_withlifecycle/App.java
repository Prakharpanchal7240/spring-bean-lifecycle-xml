package example.message_converters_withlifecycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/application-context.xml");
        
        MessageConverter bean = context.getBean("msgConverter", MessageConverter.class );
        
        System.out.println(bean);
        context.close();
    }
}


