package hos.demo.dto;

public class New_Hospital_List {
    private int id;
    private String name;
    private String state;

    public New_Hospital_List(){}

    public New_Hospital_List(int id, String name, String state){
        this.id=id;
        this.name=name;
        this.state=state;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

     public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

     public String getState(){
        return state;
    }

    public void setState(String state){
        this.state=state;
    }
}
