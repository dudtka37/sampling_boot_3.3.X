package com.lge.common.config;

import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.aop.Advisor;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.interceptor.DefaultTransactionAttribute;
import org.springframework.transaction.interceptor.NameMatchTransactionAttributeSource;
import org.springframework.transaction.interceptor.TransactionInterceptor;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Aspect
@Configuration
public class TransactionConfig {
	
	private static final Log logger = LogFactory.getLog(TransactionConfig.class);

    private static final int TX_METHOD_TIMEOUT = 60;
    private static final String AOP_POINTCUT_EXPRESSION = "execution(* *..*ServiceImpl.*(..))";

    @Qualifier("mariaTransactionManager")
    TransactionManager transactionManager;
    
    @Qualifier("oracleTransactionManager")
    TransactionManager secondTransactionManager;
    
    /**
     * @Description TransactionManager 객체 생성
     * @param
     * @return org.springframework.jdbc.datasource.TransactionManager
     */
//    @Bean
//    @Primary
//    public TransactionManager primaryTransactionManager() {
//        return new DataSourceTransactionManager(dataSource);
//    }
    
    /**
     * @Description TransactionManager 객체 생성
     * @param
     * @return org.springframework.jdbc.datasource.TransactionManager
     */
//    @Bean
//    public TransactionManager secondTransactionManager() {
//        return new DataSourceTransactionManager(secondDataSource);
//    }

     /**
     * @Description AOP CRUD prefix 기반 txAdvice 설정
     * @param
     * @return TransactionInterceptor
     */
    @Bean
    public TransactionInterceptor txAdvice() {
        DefaultTransactionAttribute txAttrRequired = new DefaultTransactionAttribute();
        txAttrRequired.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRED);
        txAttrRequired.setTimeout(TX_METHOD_TIMEOUT);

        DefaultTransactionAttribute txAttrReadOnly = new DefaultTransactionAttribute();
        txAttrReadOnly.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRED);
        txAttrReadOnly.setReadOnly(true);
        txAttrReadOnly.setTimeout(TX_METHOD_TIMEOUT);

        NameMatchTransactionAttributeSource source = new NameMatchTransactionAttributeSource();
        
        source.addTransactionalMethod("delete*", txAttrRequired);
        source.addTransactionalMethod("update*", txAttrRequired);
        source.addTransactionalMethod("insert*", txAttrRequired);
        source.addTransactionalMethod("create*", txAttrRequired);
        source.addTransactionalMethod("save*", txAttrRequired);
        
        source.addTransactionalMethod("select*", txAttrReadOnly);

        source.addTransactionalMethod("retrieve*", txAttrReadOnly);
        source.addTransactionalMethod("get*", txAttrReadOnly);
        
        return new TransactionInterceptor(transactionManager, source);
    }
    
    @Bean
    public TransactionInterceptor txAdviceSnd() {
        DefaultTransactionAttribute txAttrRequired = new DefaultTransactionAttribute();
        txAttrRequired.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRED);
        txAttrRequired.setTimeout(TX_METHOD_TIMEOUT);

        DefaultTransactionAttribute txAttrReadOnly = new DefaultTransactionAttribute();
        txAttrReadOnly.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRED);
        txAttrReadOnly.setReadOnly(true);
        txAttrReadOnly.setTimeout(TX_METHOD_TIMEOUT);

        NameMatchTransactionAttributeSource source = new NameMatchTransactionAttributeSource();
        
        source.addTransactionalMethod("delete*", txAttrRequired);
        source.addTransactionalMethod("update*", txAttrRequired);
        source.addTransactionalMethod("insert*", txAttrRequired);
        source.addTransactionalMethod("create*", txAttrRequired);
        source.addTransactionalMethod("save*", txAttrRequired);
        
        source.addTransactionalMethod("select*", txAttrReadOnly);

        source.addTransactionalMethod("retrieve*", txAttrReadOnly);
        source.addTransactionalMethod("get*", txAttrReadOnly);
        
        return new TransactionInterceptor(secondTransactionManager, source);
    }
    
    /**
     * @Description 특정 서비스에 대한 pointcut 설정
     * @param
     * @return Advisor
     */
    @Bean
    public Advisor txAdviceAdvisor() {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression(AOP_POINTCUT_EXPRESSION);
        return new DefaultPointcutAdvisor(pointcut, txAdvice());
    }
    
    @Bean
    public Advisor txAdviceAdvisorSnd() {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression(AOP_POINTCUT_EXPRESSION);
        return new DefaultPointcutAdvisor(pointcut, txAdviceSnd());
    }

}
