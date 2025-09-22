package com.ra.session09.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration    //Đánh dấu class cấu hình Spring
@EnableWebMvc     //Bật tính năng Spring MVC
@ComponentScan(basePackages = "com.ra.session09") //scan các Controller Service Repository
@EnableTransactionManagement //bật quản lý transaction cho Hibernate
public class AppConfig {
    //1 . Cấu hình viewResolver (chỉ đường tới JSP)
    @Bean
    public InternalResourceViewResolver ViewResolver() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setPrefix("/WEB-INF/views/");
        viewResolver.setSuffix(".jsp");
        return viewResolver;
    }
    //2. Cấu hình DataSoure - đi tới MySQL
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/ra_session09?useSSL=false");
        dataSource.setUsername("root");
        dataSource.setPassword("1234");
        return dataSource;

    }
    //3. Cấu hình sessionFactory
    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource());
        sessionFactory.setPackagesToScan("com.ra.session09.Model.Entity");
        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.format_sql", "true");
        sessionFactory.setHibernateProperties(props);
        return sessionFactory;
    }
    //4. Transaction Manager (Quản lý transaction)
    @Bean
    public HibernateTransactionManager transactionManager() {
        HibernateTransactionManager transactionManager = new HibernateTransactionManager();
        transactionManager.setSessionFactory(sessionFactory().getObject());
        return transactionManager;
    }
}
//Giải thích dòng chảy :
//Spring MVC config :@EnableWebMvc → bật DispatcherServlet, annotation-driven (@Controller, @RequestMapping…).
//InternalResourceViewResolver → điều hướng tới JSP trong thư mục /WEB-INF/views/.
//Hibernate config:DataSource → thông tin DB (driver, url, user, pass).
//SessionFactory → quản lý Session Hibernate, scan entity trong model/entity.
//        Transaction : HibernateTransactionManager → Spring quản lý transaction khi bạn dùng @Transactional trong service/repository.