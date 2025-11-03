package core.repository;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import core.databaseManager;

public abstract class BaseRepository<T> {

	protected final databaseManager db;
	
	protected BaseRepository(databaseManager db) {
		this.db = db;
	}
	
	protected abstract String getTableName();
	protected abstract T mapRow(ResultSet rs) throws SQLException;
	
	public List<T> findAll() throws SQLException, IOException {
		return this.db.query(this.getTableName(), null, rs -> {
			try {
				return this.mapRow(rs);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return null;
		});
	}
	
}
