package ru.kirill.userservice.dao;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.kirill.userservice.entity.User;


@Testcontainers
public abstract class DaoTestBase {


    @Container
    protected static final PostgreSQLContainer<?> POSTGRES =
            new PostgreSQLContainer<>("postgres:17")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");


    protected static SessionFactory sessionFactory;


    @BeforeAll
    static void setUpContainer() {

        POSTGRES.start();

        Configuration configuration = new Configuration();

        configuration.setProperty(
                "hibernate.connection.url",
                POSTGRES.getJdbcUrl()
        );

        configuration.setProperty(
                "hibernate.connection.username",
                POSTGRES.getUsername()
        );

        configuration.setProperty(
                "hibernate.connection.password",
                POSTGRES.getPassword()
        );


        configuration.setProperty(
                "hibernate.connection.driver_class",
                "org.postgresql.Driver"
        );


        configuration.setProperty(
                "hibernate.dialect",
                "org.hibernate.dialect.PostgreSQLDialect"
        );


        configuration.setProperty(
                "hibernate.hbm2ddl.auto",
                "create-drop"
        );


        configuration.setProperty(
                "hibernate.show_sql",
                "true"
        );


        configuration.addAnnotatedClass(User.class);


        sessionFactory = configuration.buildSessionFactory();
    }



    @AfterAll
    static void tearDown(){

        if(sessionFactory != null){
            sessionFactory.close();
        }

    }



    @BeforeEach
    void cleanTable(){

        try(var session = sessionFactory.openSession()){

            session.beginTransaction();

            session.createNativeQuery(
                    "TRUNCATE TABLE users RESTART IDENTITY"
            ).executeUpdate();


            session.getTransaction().commit();

        }
    }

}