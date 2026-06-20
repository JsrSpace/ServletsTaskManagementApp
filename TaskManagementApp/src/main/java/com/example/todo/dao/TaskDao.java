package com.example.todo.dao;

import com.example.todo.model.Task;
import com.example.todo.util.DBConnection;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskDao {
    private static final String SAVE_TASK_SQL = """
            INSERT INTO public.tasks (title, description, completed, user_id) VALUES (?, ?, ?, ?);
            """;
    private static final String FIND_BY_ID = """
            select public.tasks.id, public.tasks.title, public.tasks.description, public.tasks.completed, public.tasks.user_id 
            from public.tasks
            where public.tasks.id = ?;
            """;
    private static final String FIND_ALL_BY_USER_ID = """
            select public.tasks.id, public.tasks.title, public.tasks.description, public.tasks.completed, public.tasks.user_id
            from public.tasks
            where public.tasks.user_id = ?;
            """;
    private static final String UPDATE_TASK_SQL = """
            update public.tasks
            SET title = ?,
                description = ?,
                completed = ?,
                user_id = ?
            where id = ?
            """;
    private static final String DELETE_TASK_SQL = """
            delete from public.tasks
            where id = ?
            """;
    private static final String MARK_COMPLETED_SQL = """
            update public.tasks
            set completed = true
            where id = ?
            """;


    private static final TaskDao INSTANCE = new TaskDao();


    public Task save(Task task) {
        try (var connection = DBConnection.open();
        var statement = connection.prepareStatement(SAVE_TASK_SQL, Statement.RETURN_GENERATED_KEYS)){

            statement.setString(1, task.getTitle());
            statement.setString(2, task.getDescription());
            statement.setBoolean(3, task.getCompleted());
            statement.setLong(4, task.getUserId());

            statement.executeUpdate();
            var keys = statement.getGeneratedKeys();
            if (keys.next()) {
                task.setId(keys.getLong("id"));
            }
            return task;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Task> findById(Long id) {
        try(var connection = DBConnection.open();
        var preparedStatement = connection.prepareStatement(FIND_BY_ID)){

            preparedStatement.setLong(1, id);

            var result = preparedStatement.executeQuery();

            Task task = null;
            if (result.next()) {
                task = getTask(result);
            }

            return Optional.ofNullable(task);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Task> findAllByUserId(Long userId) {
        try (var connection = DBConnection.open();
        var preparedStatement = connection.prepareStatement(FIND_ALL_BY_USER_ID)){

            preparedStatement.setLong(1, userId);

            var result = preparedStatement.executeQuery();

            List<Task> tasks = new ArrayList<>();

            while (result.next()) {
                tasks.add(getTask(result));
            }

            return tasks;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean update(Task task) {
        try (var connection = DBConnection.open();
             var preparedStatement = connection.prepareStatement(UPDATE_TASK_SQL)) {

            preparedStatement.setString(1, task.getTitle());
            preparedStatement.setString(2, task.getDescription());
            preparedStatement.setBoolean(3, task.getCompleted());
            preparedStatement.setLong(4, task.getUserId());

            preparedStatement.setLong(5, task.getId());
            return preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(Task task) {
        try (var connection = DBConnection.open();
        var preparedStatement = connection.prepareStatement(DELETE_TASK_SQL)){

            preparedStatement.setLong(1, task.getId());

            return preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean markCompleted(Long id) {
        try (var connection = DBConnection.open();
             var preparedStatement =
                     connection.prepareStatement(MARK_COMPLETED_SQL)) {

            preparedStatement.setLong(1, id);

            return preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static Task getTask(ResultSet result) throws SQLException {
        return new Task(
                result.getLong("id"),
                result.getString("title"),
                result.getString("description"),
                result.getBoolean("completed"),
                result.getLong("user_id")
        );
    }

    public static TaskDao getINSTANCE() {
        return INSTANCE;
    }

    private TaskDao(){}
}
