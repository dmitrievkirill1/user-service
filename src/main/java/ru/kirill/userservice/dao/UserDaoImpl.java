package ru.kirill.userservice.dao;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.kirill.userservice.entity.User;

import java.util.List;


public class UserDaoImpl implements UserDao {


    private static final Logger log =
            LoggerFactory.getLogger(UserDaoImpl.class);


    private final SessionFactory sessionFactory;



    public UserDaoImpl(SessionFactory sessionFactory) {

        this.sessionFactory = sessionFactory;

    }



    @Override
    public void save(User user) {


        Session session =
                sessionFactory.openSession();


        Transaction transaction =
                session.beginTransaction();


        try {

            session.persist(user);

            log.info("Создан пользователь: {}", user);


            transaction.commit();


        } catch (Exception e) {

            transaction.rollback();

            throw e;

        } finally {

            session.close();

        }

    }



    @Override
    public User findById(Long id) {


        Session session =
                sessionFactory.openSession();


        try {

            return session.find(User.class, id);


        } finally {

            session.close();

        }

    }



    @Override
    public List<User> findAll() {


        Session session =
                sessionFactory.openSession();


        try {


            return session
                    .createQuery(
                            "from User",
                            User.class
                    )
                    .getResultList();


        } finally {

            session.close();

        }

    }



    @Override
    public void update(User user) {


        Session session =
                sessionFactory.openSession();


        Transaction transaction =
                session.beginTransaction();


        try {


            session.merge(user);


            transaction.commit();


        } catch (Exception e) {


            transaction.rollback();

            throw e;


        } finally {

            session.close();

        }

    }



    @Override
    public void delete(User user) {


        Session session =
                sessionFactory.openSession();


        Transaction transaction =
                session.beginTransaction();


        try {


            session.remove(
                    session.merge(user)
            );


            transaction.commit();


        } catch (Exception e) {


            transaction.rollback();

            throw e;


        } finally {

            session.close();

        }

    }

}