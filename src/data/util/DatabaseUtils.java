package data.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

public class DatabaseUtils {
    private static final String URL = "jdbc:postgresql://localhost:5432/demodb";
    private static final String USER = "postgres";
    private static final String PASSWORD = "password";
    private static final Logger LOGGER = Logger.getLogger(DatabaseUtils.class.getName());
    private static final String exceptionFormat = "Exception in %s, message: %s, code: %s";
    private static Connection conn;

    public static Connection getConnection() {
        if(conn == null){
            synchronized (DatabaseUtils.class){
                if(conn == null){
                    try{
                        conn = DriverManager.getConnection(URL, USER, PASSWORD);
                    } catch (SQLException e) {
                        handleSQLException("Database.Utils.getConnection",e,LOGGER);
                    }
                }
            }
        }
        return conn;
    }

    public static void handleSQLException(String methodName, SQLException e, Logger log) {
        log.warning(String.format(exceptionFormat, methodName, e.getMessage(),e.getErrorCode()));
        throw new RuntimeException(e);
    }
}
