package model;

public class TenantLogin {

    private int loginId;
    private int tenantId;
    private String username;
    private String password;

    public TenantLogin() {}

    public TenantLogin(int loginId, int tenantId, String username, String password) {
        this.loginId = loginId;
        this.tenantId = tenantId;
        this.username = username;
        this.password = password;
    }

    public int getLoginId() {
        return loginId;
    }

    public void setLoginId(int loginId) {
        this.loginId = loginId;
    }

    public int getTenantId() {
        return tenantId;
    }

    public void setTenantId(int tenantId) {
        this.tenantId = tenantId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
