package core.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import core.databaseManager;
import core.modules.UserData;

public class UserRepository extends BaseRepository<UserData> {

	public UserRepository(databaseManager db) {
		super(db);
	}

	@Override
	protected String getTableName() {
		return "users";
	}

	@Override
	protected UserData mapRow(ResultSet rs) throws SQLException {
		UserData user = new UserData();
		user.setAge(rs.getInt("age"));
		user.setFirstName(rs.getString("first_name"));
		user.setLastName(rs.getString("last_name"));
		user.setEmail(rs.getString("email"));
		user.setUsername(rs.getString("username"));
		return user;
	}

}
