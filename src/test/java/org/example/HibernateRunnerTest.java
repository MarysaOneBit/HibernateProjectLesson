package org.example;

import org.example.entity.User;
import org.junit.jupiter.api.Test;

import javax.persistence.Column;
import javax.persistence.Table;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

class HibernateRunnerTest {

    /*@Test
    public void testHibernateRunner() throws SQLException, IllegalAccessException {
      var user =  User.builder()
                .username("Marysa1")
                .firstname("Danil")
                .lastname("Smith")
                .birthDate(LocalDate.of(2003, 1, 1))
                .age(23)
                .build();

      var sql = """
              insert into
              %s
              (%s)
              values
              (%s)
              """;
        var table_name = Optional.ofNullable(user.getClass().getAnnotation(Table.class))
                .map(table->table.schema()+"."+table.name())
                .orElse(user.getClass().getName());
        Field[] fields = user.getClass().getDeclaredFields();

        var fields_name =  Arrays.stream(fields)
                .map(field->Optional.ofNullable(field.getAnnotation(Column.class))
                        .map(Column::name)
                        .orElse(field.getName())

                ).collect(Collectors.joining(", "));

        var columnValues = Arrays.stream(fields)
                .map(field->"?")
                .collect(Collectors.joining(", "));

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/newdb",
                "root","root");
        PreparedStatement preparedStatement = connection
                .prepareStatement(sql.formatted(table_name, fields_name,columnValues));

        for (int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true); // Не можем получить доустп к private полям
            preparedStatement.setObject(i+1, fields[i].get(user));
        }
        System.out.println(preparedStatement);
        preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
*/

}