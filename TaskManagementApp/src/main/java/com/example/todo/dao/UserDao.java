package com.example.todo.dao;

import com.example.todo.model.User;
import com.example.todo.util.DBConnection;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

public class UserDao {

    private static final String SAVE_USER_SQL = """
    INSERT INTO public.users (USERNAME, PASSWORD) VALUES (?, ?);
    """;
    private static final String FIND_BY_ID_SQL = """
    select public.users.id, public.users.username, public.users.password 
    from public.users
    where public.users.id = ?;
    """;
    private static final String FIND_BY_USERNAME_SQL = """
    select public.users.id, public.users.username, public.users.password 
    from public.users
    where public.users.username = ?;
    """;
    private static final UserDao INSTANCE = new UserDao();

    public User save(User user) {
        try (var connection = DBConnection.open();
        var preparedStatement = connection.prepareStatement(SAVE_USER_SQL, Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getPassword());

            preparedStatement.executeUpdate();

            var keys = preparedStatement.getGeneratedKeys();
            if (keys.next()) {
                user.setId(keys.getLong("id"));
            }

            return user;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<User> findByUsername(String username) {
        try (var connection = DBConnection.open();
        var preparedStatement = connection.prepareStatement(FIND_BY_USERNAME_SQL)){

            preparedStatement.setString(1, username);

            var result = preparedStatement.executeQuery();
            User user = null;
            if (result.next()) {
                user = getUser(result);
            }

            return Optional.ofNullable(user);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<User> findById(Long id) {
        try (var connection = DBConnection.open();
        var preparedStatement = connection.prepareStatement(FIND_BY_ID_SQL)){

            preparedStatement.setLong(1, id);

            var result = preparedStatement.executeQuery();
            User user = null;
            if (result.next()) {
                user = getUser(result);
            }

            return Optional.ofNullable(user);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static User getUser(ResultSet result) throws SQLException {
        return new User(
                result.getLong("id"),
                result.getString("username"),
                result.getString("password")
        );
    }



    public static UserDao getINSTANCE() {
        return INSTANCE;
    }

    private UserDao(){}
}
