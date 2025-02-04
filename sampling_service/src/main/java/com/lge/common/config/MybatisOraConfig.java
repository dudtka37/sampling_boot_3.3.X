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
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

@Configuration
@MapperScan(basePackages = {"com.lge.common"}, sqlSessionFactoryRef = "sqlSessionFactoryOracle")
public class MybatisOraConfig {

    @Autowired
    @Qualifier("oracleDataSource")
    private DataSource ds1;
    
    @Autowired
    private ApplicationContext applicationContext;
    
    @Bean(name = "oracleTransactionManager")
//    @Primary
    public DataSourceTransactionManager masterTransactionManager() {
        return new DataSourceTransactionManager(ds1);
    }
    
    @Bean(name = "sqlSessionFactoryOracle")
//    @Primary
    public SqlSessionFactory sqlSessionFactoryOracle() throws Exception {
    	System.out.println("oracle");
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(ds1);
        factoryBean.setMapperLocations(applicationContext.getResources("classpath:/sql/**/*.xml"));
        factoryBean.setTypeAliasesPackage("com.lge.common.util");
        return factoryBean.getObject();
    }

    @Bean(name = "sqlSessionTemplateOracle")
//    @Primary
    public SqlSessionTemplate sqlSessionTemplateOracle() throws Exception {
        SqlSessionTemplate template = new SqlSessionTemplate(sqlSessionFactoryOracle()); //        Factory
        return template;
    }
    
//    @Bean
//    @Primary
//	public CommonDao oraCommonDao() throws Exception {
//		CommonDao commonDao = new CommonDao();
//		commonDao.setSqlSessionFactory(sqlSessionFactoryOracle());
//		return commonDao;
//	}
}
