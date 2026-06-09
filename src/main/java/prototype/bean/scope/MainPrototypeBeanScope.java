package prototype.bean.scope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainPrototypeBeanScope {
public static void main(String[] args) {
	ApplicationContext ac=new ClassPathXmlApplicationContext("PrototypeBeanScope.xml");
	
	PrototypeBeanScope ptbs=ac.getBean(PrototypeBeanScope.class);
	System.out.println(ptbs.hashCode());
	
	PrototypeBeanScope ptbs1=ac.getBean(PrototypeBeanScope.class);
	System.out.println(ptbs1.hashCode());
}
}
