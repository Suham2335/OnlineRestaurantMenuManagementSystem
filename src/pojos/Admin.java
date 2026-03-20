package pojos;

public class Admin {
    private int adminId;
    private String username;
    private String passwordHash;

    // Default
    public Admin() {
        this.adminId = 0;
        this.username = "admin";
        this.passwordHash = "1234";
    }

    // Parameterized
    public Admin(int adminId, String username, String passwordHash) {
        this.adminId = adminId;
        this.username = username;
        this.passwordHash = passwordHash;
        
    }

    // Copy
    public Admin(Admin a) {
        this.adminId = a.adminId;
        this.username = a.username;
        this.passwordHash = a.passwordHash;
    }

    public int getAdminId() {
		return adminId;
	}

	public void setAdminId(int adminId) {
		this.adminId = adminId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public boolean login(String username, String passwordHash) {
        return this.username.equals(username) && this.passwordHash.equals(passwordHash);
    }

    @Override
    public String toString() {
        return "Admin [ID=" + adminId + ", Username=" + username + "]";
    }
}
