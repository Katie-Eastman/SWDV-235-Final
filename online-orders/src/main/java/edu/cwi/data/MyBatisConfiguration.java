package edu.cwi.data;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.transaction.TransactionFactory;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;

import javax.sql.DataSource;

public class MyBatisConfiguration {

    private static SqlSessionFactory sqlSessionFactory;

    static {

        // Configure HikariCP
        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setJdbcUrl("jdbc:mysql://localhost:3306/online_orders");
        hikariConfig.setUsername("root");
        hikariConfig.setPassword("mysqlsa");
        hikariConfig.setDriverClassName("com.mysql.cj.jdbc.Driver");

        DataSource dataSource = new HikariDataSource(hikariConfig);

        // Configure MyBatis environment
        TransactionFactory transactionFactory = new JdbcTransactionFactory();

        Environment environment = new Environment(
            "development",
            transactionFactory,
            dataSource
        );

        // Configure MyBatis
        Configuration configuration = new Configuration(environment);

        // Register mapper interfaces
        configuration.addMapper(UserMapper.class);
        configuration.addMapper(OrderMapper.class);
        configuration.addMapper(OrderItemMapper.class);

        // Automatically map database column names to Java fields
        configuration.setMapUnderscoreToCamelCase(true);

        // Build SqlSessionFactory
        sqlSessionFactory = new SqlSessionFactoryBuilder()
            .build(configuration);
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
}
