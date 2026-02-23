package app.dao;

import app.model.User;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager em;


    @Override
    public User findById(Long id) {
        return em.find(User.class, id);
    }


    @Override
    public void saveUser(String name, String lastName, String nationality) {
        User user = new User(name, lastName, nationality);
        em.persist(user);
    }


    @Override
    public void deleteUser(Long id) {
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
    }


    @Override
    public void editUser(Long id, String name, String lastName, String nationality) {
        User user = em.find(User.class, id);
        if (user != null) {
            user.setNationality(nationality);
            user.setName(name);
            user.setLastName(lastName);
        }
    }

    @Override
    public List<User> showUsers() {
        return em.createQuery("FROM User", User.class).getResultList();
    }
}
