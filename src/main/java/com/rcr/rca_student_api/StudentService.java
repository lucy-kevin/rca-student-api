package com.rcr.rca_student_api;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // convert entity to response DTO
    private StudentResponseDTO toResponseDTO(Student student) {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCountry(student.getCountry());
        dto.setTrackOfInterest(student.getTrackOfInterest());
        dto.setStatus(student.getStatus());
        return dto;
    }

    // convert request DTO to entity
    private Student toEntity(StudentRequestDTO dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCountry(dto.getCountry());
        student.setTrackOfInterest(dto.getTrackOfInterest());
        student.setGender(dto.getGender());
        student.setAge(dto.getAge());
        student.setHoursAvailable(dto.getHoursAvailable());
        return student;
    }

    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return toResponseDTO(student);
    }

    public StudentResponseDTO registerStudent(StudentRequestDTO dto) {
        Student student = toEntity(dto);
        return toResponseDTO(studentRepository.save(student));
    }

    public StudentResponseDTO updateStatus(Long id, String status) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        student.setStatus(status);
        return toResponseDTO(studentRepository.save(student));
    }

    public void deleteStudent(Long id) {
        studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        studentRepository.deleteById(id);
    }
}