package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import java.util.List;

public class UserDaoHibernateImpl implements UserDao {

    public UserDaoHibernateImpl() {}

    @Override
    public void createUsersTable() {
        try (Session session = Util.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            
            String sql = "CREATE TABLE IF NOT EXISTS users (" +
                         "id BIGINT PRIMARY KEY AUTO_INCREMENT, " +
                         "name VARCHAR(45) NOT NULL, " +
                         "lastName VARCHAR(45) NOT NULL, " +
                         "age TINYINT NOT NULL)";
                         
            NativeQuery query = session.createNativeQuery(sql);
            query.executeUpdate();
            
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void dropUsersTable() {
        try (Session session = Util.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            
            String sql = "DROP TABLE IF EXISTS users";
            NativeQuery query = session.createNativeQuery(sql);
            query.executeUpdate();
            
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        try (Session session = Util.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            
            User user = new User();
            user.setName(name);
            user.setLastName(lastName);
            user.setAge(age);
            
            session.save(user); 
            
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void removeUserById(long id) {
        try (Session session = Util.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            
            User user = session.get(User.class, id); 
            if (user != null) {
                session.delete(user);
            }
            
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<User> getAllUsers() {
        try (Session session = Util.getSessionFactory().openSession()) {
            return session.createQuery("FROM User", User.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void cleanUsersTable() {
        try (Session session = Util.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            
            String sql = "TRUNCATE TABLE users";
            NativeQuery query = session.createNativeQuery(sql);
            query.executeUpdate();
            
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}