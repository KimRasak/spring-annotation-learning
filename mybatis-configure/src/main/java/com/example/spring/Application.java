package com.example.spring;

import com.example.spring.entity.Big;
import com.example.spring.entity.BigExample;
import com.example.spring.mapper.BigMapper;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/***
 * 使用EnableConfigurationProperties引入MyConfig
 * MyComponent已使用@Component注册为组件，直接用@Autowired引入即可
 */
@SpringBootApplication
@MapperScan(basePackages = "com.example.spring.mapper")
@EnableConfigurationProperties(MyConfig.class)
public class Application implements CommandLineRunner {

	@Autowired BigMapper bigMapper;

	@Autowired MyComponent component;
	@Autowired MyConfig config;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// insertRows
		System.out.println(component.getName());
		System.out.println(config.getAge());
	}

	private void insertRows() {
		for (int i = 0; i < 1000000; i++) {
			Big line = new Big();
			line.setNumber(2);
			bigMapper.insertSelective(line);
			if (i % 1000 == 0)
				System.out.println("insert " + i + " line.");
		}
	}
}
