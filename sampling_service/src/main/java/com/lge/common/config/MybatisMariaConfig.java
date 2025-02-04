package com.lge.common.config;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@MapperScan(basePackages = {"com.lge.common"}, sqlSessionFactoryRef = "sqlSessionFactoryMaria")
@EnableTransactionManagement
public class MybatisMariaConfig {

	@Autowired
    @Qualifier("mariaDataSource")
    private DataSource ds2;
	
	@Autowired
	private ApplicationContext applicationContext;

    @Bean(name = "sqlSessionFactoryMaria")
//    @Primary
    public SqlSessionFactory sqlSessionFactoryMaria() throws Exception {
    	System.out.println("maria");
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(ds2);
        factoryBean.setMapperLocations(applicationContext.getResources("classpath:/sql/**/*.xml"));
        factoryBean.setTypeAliasesPackage("com.lge.common.util");
        return factoryBean.getObject();
    }

    @Bean(name = "sqlSessionTemplateMaria")
//    @Primary
    public SqlSessionTemplate sqlSessionTemplateMaria() throws Exception {
        SqlSessionTemplate template = new SqlSessionTemplate(sqlSessionFactoryMaria()); //        Factory
        return template;
    }
    
//	@Bean
//	@Qualifier("mariaCommonDao")
//	public CommonDao mariaCommonDao() throws Exception {
//		CommonDao commonDao = new CommonDao();
//		commonDao.setSqlSessionFactory(sqlSessionFactoryMaria());
//		return commonDao;
//	}
}
