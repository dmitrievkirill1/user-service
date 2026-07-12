package ru.kirill.userservice.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.kirill.userservice.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ru.kirill.userservice.util.HibernateUtil;
import java.util.List;

public class UserDaoImpl implements UserDao {

    private static final Logger log = LoggerFactory.getLogger(UserDaoImpl.class);
    @Override
    public void save(User user) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(user);

        log.info("Сохранение пользователя {}", user);

        transaction.commit();

        session.close();
    }

    @Override
    public User findById(Long id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        User user = session.find(User.class, id);

        session.close();

        return user;
    }

    @Override
    public List<User> findAll() {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        List<User> users = session
                .createQuery("from User", User.class)
                .getResultList();

        session.close();

        return users;
    }

    @Override
    public void update(User user) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction transaction = session.beginTransaction();

        session.merge(user);

        transaction.commit();

        session.close();
    }

    @Override
    public void delete(User user) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction transaction = session.beginTransaction();

        session.remove(user);

        transaction.commit();

        session.close();
    }
}