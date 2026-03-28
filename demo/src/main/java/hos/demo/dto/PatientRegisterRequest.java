package hos.demo.dto;

public class PatientRegisterRequest {

    private String name;
    private String email;
    private int age;
    private String phone;
    private String password;
    private String gender;
    private String blood_group;
    private String address;

    public PatientRegisterRequest() {}
    
    public String getGender(){
        return gender;
    }

    public String getBlood_group(){
        return blood_group;
    }

    public String getAddress(){
        return address;
    }

    public void setGender(String gender){
        this.gender=gender;
    }
    public void setBlood_group(String blood_group){
        this.blood_group=blood_group;
    }
    public void setAddress(String address){
        this.address=address;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
