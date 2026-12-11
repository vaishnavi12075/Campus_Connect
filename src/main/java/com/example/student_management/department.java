package com.example.student_management;
import jakarta.persistence.*;
import java.util.*;
@Entity
@Table(
        name="departments",
        uniqueConstraints = {
                @UniqueConstraint(
                        name="uk_department_code",
                        columnNames = "code"
                )
        }
)

public class department {
//    no need to post id as it creates itself

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    private Integer id;
    @Column(nullable=false,length=100)
    private String name;
    @Column(nullable=false,length=10)
    private String code;
    @Column(length=500)
    private String description;
    @OneToMany(mappedBy="dept",fetch=FetchType.LAZY)
    private List<Student> students=new ArrayList<>();
    public department(){

    }
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getCode(){
        return code;
    }
    public void setCode(String code){
        this.code=code;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }

}
