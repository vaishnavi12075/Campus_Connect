package com.example.student_management.Repository;
import com.example.student_management.department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
//<ENTITYTYPE,PRIMARYKEYTYPE>
public interface DepartmentRepository extends JpaRepository<department,Integer>{
    boolean existsByCode(String code);
//    to check if already the dept code exists for checking if its duplicat eone'

//THIS REMAINS TO BE EMPTY WITHOUT ANY MEHTODS AS IT CREATES THEM DYNAMICALLY

}

