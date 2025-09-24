public class Domain {

    Long id = 0L;
    String name = "";

    Long parId = 0L;


    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }

    public Long getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }


    public void setParId(Long parId) {
        this.parId = parId;
    }
    public Long getParId() {
        return this.parId;
    }
}
