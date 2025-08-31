package org.example;

import org.example.converter.BirthdayConverter;
import org.example.entity.Birthday;
import org.example.entity.Role;
import org.example.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class HibernateRunner {
    public static void main(String[] args) {
        Configuration config = new Configuration().configure();
        config.configure("hibernate.cfg.xml");
        config.addAttributeConverter(new BirthdayConverter(), true);

        try (SessionFactory sessionFactory = config.buildSessionFactory(); Session session = sessionFactory.openSession()) {

            session.beginTransaction();
            User user = User.builder()
                    .username("Marysa")
                    .firstname("Danil")
                    .lastname("Smith")
                    .birthDate(new Birthday(LocalDate.of(2003, 1, 1)))

                    .role(Role.ADMIN)
                    .build();

         //   session.save(user); Сохраняет запись
         //   session.update(user); Обновляет
         //   session.saveOrUpdate(user); Сохраняет если нету и если есть обновляет
            //   session.delete(user); Удаляем
            User user1 = session.get(User.class, "Marysa");
            System.out.println(user1);
            session.getTransaction().commit();
        }
    }
}