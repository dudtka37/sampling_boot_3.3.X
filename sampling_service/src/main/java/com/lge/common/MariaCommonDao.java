package com.lge.common;

import java.util.List;

import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import jakarta.annotation.Resource;

@Repository("mariaCommonDao")
public class MariaCommonDao extends SqlSessionDaoSupport{
//	public class CommonDao extends SqlSessionDaoSupport{
	
	private static final Logger LOGGER = LoggerFactory.getLogger(com.lge.common.MariaCommonDao.class);
	
	@Resource(name="sqlSessionFactoryMaria")
	public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
		super.setSqlSessionFactory(sqlSessionFactory);
	}
	
//	@Autowired
//	@Qualifier("sqlSessionTemplateOracle")
//	private SqlSessionTemplate sqlSession;
	
	/**
     * 데이터를 추가함
     * @param sqlId String SQL ID
     * @param params T 파라미터 타입 클래스
     * @param <T> 파라미터 타입
     * @return int 추가 건수
     */
    public <T> int insert(String sqlId, T params) {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Executed Insert SQL ID :: {}", sqlId);
        }
        return getSqlSession().insert(sqlId, params);
    }

    /**
     * 데이터를 변경
     * @param sqlId String SQL ID
     * @param params T 입력 파라미터
     * @param <T> Type 입력 파라미터 타입
     * @return int 변경건수
     */
    public  <T> int update(String sqlId, T params) {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Executed Update SQL ID :: {}", sqlId);
        }

        return  getSqlSession().update(sqlId, params);
    }


    /**
     * 데이터를 삭제함
     * @param sqlId String SQL ID
     * @param params T 입력 파라미터
     * @param <T> Type 입력파라미터 타입
     * @return int 삭제건수
     */
    public  <T> int delete(String sqlId, T params) {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Executed Delete SQL ID :: {}", sqlId);
        }

        return  getSqlSession().delete(sqlId, params);
    }


    /**
     * 한건 데이터를 조회함
     * @param sqlId String SQL ID
     * @param <T> Type 결과 타입 클래스
     * @return T 조회결과
     */
    public <T> T select(String sqlId) {
        return select(sqlId, null);
    }

    /**
     * 한건의 데이터를 조회함
     * @param sqlId String SQL ID
     * @param param V 파라미터
     * @return T 조회건수
     */
    public <T, V> T select(String sqlId, V param) {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Excuted Select SQL ID :: {}", sqlId);
        }

        return  getSqlSession().selectOne(sqlId, param);
    }

    /**
     * 다건의 데이터를 조회함
     * @param sqlId String SQL ID
     * @return {@code List<E>} 조회결과
     */
    public <E> List<E> selectList(String sqlId) {
        return selectList(sqlId, null);
    }

    /**
     * 다건의 데이터를 조회함
     * @param sqlId String SQL ID
     * @param param V 파라미터
     * @return {@code List<E>} 조회결과
     */
    public <E, V> List<E> selectList(String sqlId, V param)  {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Executed Select List SQL ID :: {}", sqlId);
        }

        return  getSqlSession().selectList(sqlId, param);
    }

    /**
     * 다건의 데이터를 조회함
     * @param sqlId String SQL ID
     * @param param T 파라미터
     * @param rowBound RowBounds
     * @return {@code List<E>} 조회결과
     */
    public  <T, E> List<E> selectList(String sqlId, T param, RowBounds rowBound) {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Executed Select List SQL ID :: {}", sqlId);
        }

        return  getSqlSession().selectList(sqlId, param, rowBound);
    }

    /**
     * 다건의 데이터를 조회하지만 결과를 반환하지 않음
     * @param sqlId String SQL ID
     * @param param T 파라미터 타입
     * @param resultHandler ResultHandler 조회결과를 처리하는 Handler
     */
    public  <T> void  selectList(String sqlId, T param, ResultHandler<T> resultHandler) {
    	getSqlSession().select(sqlId, param, resultHandler);
    }
}