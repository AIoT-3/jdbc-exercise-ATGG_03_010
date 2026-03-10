package com.nhnacademy.jdbc.util;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import java.sql.Connection;
import java.sql.SQLException;

@Slf4j
class DbUtilsTest {
    private static Connection connection = null;

    @BeforeAll // 테스트 시작되기 전에 딱 한번 실행
    static void setUp(){ // 테스트를 위해 테스트 시작 전 DB 서버로 가는 다리 연결
        log.info("connection open()");
        connection = DbUtils.getConnection();
    }

    @Test
    @DisplayName("connected")
    void connectionTest(){
        Assertions.assertNotNull(connection);
    }

    @Test
    @DisplayName("mysql driver load : success")
    void mtsql_driverLoadTest(){
        try { // pom.xml에 잘 입력 했나 확인
            Class<?> driver = Class.forName("com.mysql.cj.jdbc.Driver");
            log.info("driver:{}", driver.getName());
            Assertions.assertEquals(driver.getName(),com.mysql.cj.jdbc.Driver.class.getName()); // 드라이브 명 일치 검사
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("mariadb driver load :fail")
    void mariadb_driverLoadTest(){
        Assertions.assertThrows(ClassNotFoundException.class,()->{
            Class.forName("org.mariadb.jdbc.Driver");
        });
    }

    @AfterAll
    static void release() {
        log.info("connection close()");
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}