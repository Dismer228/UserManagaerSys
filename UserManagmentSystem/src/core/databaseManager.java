package core;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.util.Properties;
import java.util.function.Function;

public class databaseManager {
	
	String url;
	String user;
	String password;
	private Connection conn;
	
	public databaseManager(String _url, String _user, String _password) throws SQLException {
		this.url = _url;
		this.user = _user;
		this.password = _password;
		conn = this.getConnection();
	}
	
	public databaseManager() throws FileNotFoundException, IOException, SQLException {
		Properties props = new Properties();
		props.load(new FileInputStream("resource/config.properties"));
		
		this.url = props.getProperty("db.url");
		this.user = props.getProperty("db.user");
		this.password = props.getProperty("db.password");
		conn = this.getConnection();
	}
	
	private Connection getConnection() throws SQLException {
		return DriverManager.getConnection(this.url, this.user, this.password);
	}
	
	public <T> List<T> query (
			String table,
			List<String> columns,
			Function<ResultSet, T> mapper
			) throws SQLException {
		
		String cols = (columns == null || columns.isEmpty()) ? "*" : String.join(", ", columns);
		StringBuilder sql = new StringBuilder("SELECT ").append(cols).append(" FROM ").append(table);
		
		try(PreparedStatement ps = this.conn.prepareStatement(sql.toString())) {
			try(ResultSet rs = ps.executeQuery()) {
				List<T> res = new ArrayList<>();
				while(rs.next()) {
					res.add(mapper.apply(rs));
				}
				return res;
			}
		}
	}
	
}
