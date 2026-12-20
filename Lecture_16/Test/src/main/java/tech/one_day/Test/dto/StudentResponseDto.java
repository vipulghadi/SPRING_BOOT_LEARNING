package tech.one_day.Test.dto;



public class StudentResponseDto {
    private Long id;
    private  String name;
    private  String email;
    private Boolean isDeleted;

    public  StudentResponseDto(Long id,String name,String email,Boolean isDeleted){
        this.id=id;
        this.name=name;
        this.email=email;
        this.isDeleted=isDeleted;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean is_deleted) {

        this.isDeleted = isDeleted;
    }
}
