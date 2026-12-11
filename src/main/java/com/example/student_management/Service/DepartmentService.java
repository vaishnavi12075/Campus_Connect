package com.example.student_management.Service;
import com.example.student_management.department;
import com.example.student_management.Repository.DepartmentRepository;
import com.example.student_management.dto.DepartmentRequest;
import com.example.student_management.dto.DepartmentResponse;
import com.example.student_management.dto.DepartmentUpdateRequest;
import com.example.student_management.exception.DuplicateDepartmentCodeException;
import com.example.student_management.exception.DepartmentNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepo;
    public DepartmentService(DepartmentRepository departmentRepo){
        this.departmentRepo=departmentRepo;
    }
    private DepartmentResponse convertToResponse(department department){
        DepartmentResponse response = new DepartmentResponse();

        response.setId(department.getId());
        response.setName(department.getName());
        response.setCode(department.getCode());
        response.setDescription(department.getDescription());

        return response;

    }

    public DepartmentResponse createDepartment(DepartmentRequest request) {
        System.out.println("DTO code: " + request.getCode());


        // Step 1: Check whether department code already exists
        if (departmentRepo.existsByCode(request.getCode())) {
            throw new DuplicateDepartmentCodeException(
                    "Department code " + request.getCode() + " already exists"
            );
        }

        // Step 2: Create a new Department entity
        department dept = new department();

        // Step 3: Copy request data into the entity
        dept.setName(request.getName());
        dept.setCode(request.getCode());
        dept.setDescription(request.getDescription());
        System.out.println("Entity code: " + dept.getCode());

        // Step 4: Save the entity in PostgreSQL
        department savedDepartment = departmentRepo.save(dept);

        // Step 5: Convert saved entity into response DTO
        return convertToResponse(savedDepartment);
    }

    public List<DepartmentResponse> getAllDepartments() {

        // Step 1: Retrieve all departments from the database
        List<department> departments = departmentRepo.findAll();

        // Step 2: Convert each Department entity into DepartmentResponse
        return departments.stream()
                .map(this::convertToResponse)
                .toList();
    }
    public DepartmentResponse getDepartmentById(Integer id) {

        department dept = departmentRepo.findById(id)
                .orElseThrow(() ->
                        new DepartmentNotFoundException(
                                "Department not found with ID: " + id
                        )
                );

        return convertToResponse(dept);
    }
    public DepartmentResponse updateDepartment(
            Integer id, DepartmentUpdateRequest request) {

        department dept= departmentRepo.findById(id)
                .orElseThrow(() ->
                        new DepartmentNotFoundException(
                                "Department not found with ID: " + id
                        )
                );

        // Check duplicate code only if the code is being changed
        if (!dept.getCode().equals(request.getCode())
                && departmentRepo.existsByCode(request.getCode())) {

            throw new DuplicateDepartmentCodeException(
                    "Department code " + request.getCode() + " already exists"
            );
        }

        dept.setName(request.getName());
        dept.setCode(request.getCode());
        dept.setDescription(request.getDescription());

        department updatedDepartment = departmentRepo.save(dept);

        return convertToResponse(updatedDepartment);
    }

    // 5. Delete a department using its ID
    public boolean deleteDepartment(Integer id) {

        department dept = departmentRepo.findById(id)
                .orElseThrow(() ->
                        new DepartmentNotFoundException(
                                "Department not found with ID: " + id
                        )
                );

        departmentRepo.delete(dept);

        return true;
    }




}
