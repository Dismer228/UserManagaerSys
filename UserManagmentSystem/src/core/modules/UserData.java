package core.modules;

public class UserData {
	
	private Integer userID;

	private String username;
	
	private String email;
	
	private Integer age;
	
	private String firstName;
	
	private String lastName;
	
	public Integer getUserID() {
		return userID;
	}

	public void setUserID(Integer userID) {
		this.userID = userID;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	@Override
	public String toString() {
		return "UserData [userID=" + userID + ", username=" + username + ", email=" + email + ", age=" + age
				+ ", firstName=" + firstName + ", lastName=" + lastName + "]";
	}
	
}
