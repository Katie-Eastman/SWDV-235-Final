package edu.cwi;

import edu.cwi.data.MyBatisConfiguration;
import org.apache.ibatis.session.SqlSession;

public class Main {

    public static void main(String[] args) {

        System.out.println("Testing database connection...");

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            String database = session.getConnection()
                .getCatalog();

            System.out.println("Connected successfully!");
            System.out.println("Database: " + database);

        } catch (Exception e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
