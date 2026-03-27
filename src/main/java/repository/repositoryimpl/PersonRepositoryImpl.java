package repository.repositoryimpl;

import config.jdbcConfig;
import entity.Person;
import repository.PersonRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class PersonRepositoryImpl implements PersonRepository {


    @Override
    public void createTablePersons() {
        String sql = "CREATE TABLE IF NOT EXISTS persons (" +
                "id BIGSERIAL PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "age INT, " +
                "gender VARCHAR(10), " +
                "email VARCHAR(50))";
        try (Connection conn = jdbcConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Таблица ийгиликтүү түзүлдү.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void insertPerson(Person person) {
        String sql = "INSERT INTO persons (name, age, gender, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = jdbcConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, person.getName());
            pstmt.setInt(2, person.getAge());
            pstmt.setString(3, person.getGender());
            pstmt.setString(4, person.getEmail());
            pstmt.executeUpdate();
            System.out.println(person.getName() + " базага кошулду.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updatePerson(Long id, Person person) {

        String sql = "UPDATE persons SET name=?, age=?, gender=?, email=? WHERE id=?";
        try (Connection conn = jdbcConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, person.getName());
            pstmt.setInt(2, person.getAge());
            pstmt.setString(3, person.getGender());
            pstmt.setString(4, person.getEmail());
            pstmt.setLong(5, id);
            pstmt.executeUpdate();
            System.out.println("Маалымат жаңыртылды.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Person findPersonById(Long id) {
        String sql = "SELECT * FROM persons WHERE id = ?";
        try (Connection conn = jdbcConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Person p = new Person(); // Бош объект түзөбүз
                p.setId(rs.getLong("id"));
                p.setName(rs.getString("name"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setEmail(rs.getString("email"));
                return p;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deletePersonById(Long id) {
        String sql = "DELETE FROM persons WHERE id = ?";
        try (Connection conn = jdbcConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            System.out.println("ID " + id + " өчүрүлдү.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Person> findAllPersons() {
        List<Person> list = new ArrayList<>();
        String sql = "SELECT * FROM persons";

        try (Connection conn = jdbcConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Person p = new Person();
                p.setId(rs.getLong("id"));
                p.setName(rs.getString("name"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setEmail(rs.getString("email"));

                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    }


