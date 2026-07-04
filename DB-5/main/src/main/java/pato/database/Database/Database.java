package pato.database.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private final String jdbcUrl;
    private final String jdbcUser;
    private final String jdbcPassword;

    private CreateDeleteDatabase createDeleteDatabase;
    private FillDatabase fillDatabase;
    private SelectManagers selectManagers;
    private TableManagers tableManagers;

    public Database(String jdbcDriver, String jdbcUrl, String jdbcUser, String jdbcPassword)
            throws ClassNotFoundException {
        Class.forName(jdbcDriver);
        this.jdbcUrl = jdbcUrl;
        this.jdbcUser = jdbcUser;
        this.jdbcPassword = jdbcPassword;

        this.createDeleteDatabase = new CreateDeleteDatabase();
        this.fillDatabase = new FillDatabase();
        this.selectManagers = new SelectManagers();
        this.tableManagers = new TableManagers();
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
    }

    public CreateDeleteDatabase getCreateDeleteDatabase() {
        return createDeleteDatabase;
    }

    public FillDatabase getFillDatabase() {
        return fillDatabase;
    }

    public SelectManagers getSelectManagers() {
        return selectManagers;
    }

    public TableManagers getTableManagers() {
        return tableManagers;
    }
}
