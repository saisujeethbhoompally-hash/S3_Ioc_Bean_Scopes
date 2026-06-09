package singleton.bean.scope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainSingletonBeanScope {
public static void main(String[] args) {
	ApplicationContext ac=new ClassPathXmlApplicationContext("SingletonBeanScope.xml");
	SingletonBeanScope sbs=ac.getBean(SingletonBeanScope.class);
	System.out.println(sbs.hashCode());
	
	SingletonBeanScope sbs1=ac.getBean(SingletonBeanScope.class);
	System.out.println(sbs1.hashCode());
}
}
