package hos.demo.dto;

public class LoginResponse {
    private String role;
    
    public LoginResponse(){}

    public LoginResponse(String role){
        this.role=role;
    }
    public String getRole(){
        return role;
    }
}
