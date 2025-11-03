package core;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import core.logic.LoginSystem;
import core.modules.UserData;
import core.repository.UserRepository;

import java.util.ArrayList;

public class UMSBootApplication {

	static LoginSystem _loginSystem = new LoginSystem();
	
	static databaseManager _databaseManager;
	
	
	public static void main(String[] args) throws FileNotFoundException, IOException, SQLException {
		
		_databaseManager = new databaseManager();
		UserRepository ur = new UserRepository(_databaseManager);
		List<UserData> user = ur.findAll();
		
		System.out.println(user.toString());
		
	}

}
