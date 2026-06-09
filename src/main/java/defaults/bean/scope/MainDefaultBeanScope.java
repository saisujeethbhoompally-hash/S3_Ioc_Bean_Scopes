package defaults.bean.scope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainDefaultBeanScope {
public static void main(String[] args) {
	ApplicationContext ac=new ClassPathXmlApplicationContext("DefaultBeanScope.xml");
	
	DefaultBeanScope dbs=ac.getBean(DefaultBeanScope.class);
	System.out.println(dbs.hashCode());
	
	DefaultBeanScope dbs1=ac.getBean(DefaultBeanScope.class);
	System.out.println(dbs1.hashCode());
	
}
}
