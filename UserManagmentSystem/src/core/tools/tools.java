package core.tools;

import java.io.Console;
import java.util.Scanner;

public class tools {
	
	/*
	 * This function is responsible for letting user input password safely.
	 */
	public String passwordInput() {
		Scanner _scan = new Scanner(System.in);
		String _password = "";
		Console console = System.console();
		if (console != null) {
			char[] _passArray = console.readPassword("Password: ");
			_password = new String(_passArray);
		} else {
            System.out.print("Password (visible): ");
            _password = _scan.nextLine();
        }
		return _password;
	}
	
	
}
