package core.logic;

import java.util.Scanner;

import core.tools.tools;

public class LoginSystem extends tools{
	
	public void loginInterface() {
		Scanner _scan = new Scanner(System.in);
		System.out.println("Email: ");
		String _email = _scan.nextLine();
		String _password = passwordInput();
	
	}
}
