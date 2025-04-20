package app.english_learning_app.model.dto.request;


public class UserRegisterRequestDto  {

    private String userName;
    private String email;
    private String deviceId;

    public UserRegisterRequestDto(String userName, String email, String deviceId) {
        this.userName = userName;
        this.email = email;
        this.deviceId = deviceId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
}
