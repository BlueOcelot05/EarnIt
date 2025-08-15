package dao;

import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import model.Student;
/**
 *  DAO class for managing students stored in a JSON file.
 */
public enum StudentDao {
    INSTANCE;

    private static final String STUDENTS_JSON = "path/to/students.json";

    private Map<Integer, Student> studentsMap = new HashMap<>();
    /**
     * Retrieves a student by their ID.
     *
     * @param studentId the ID of the student to retrieve
     * @return the Student object corresponding to the specified ID
     */
    public Student getStudentById(int studentId) {
        return studentsMap.get(studentId);
    }
    /**
     * Adds a new student to the map.
     *
     * @param student the Student object to be added
     */
    public void addStudent(Student student) {
        studentsMap.put(student.getId(), student);
    }
    /**
     * Updates the information of an existing student.
     *
     * @param updatedStudent the Student object with updated information
     * @throws NotFoundException if the student with the specified ID is not found
     */
    public void updateStudent(Student updatedStudent) {
        if (!studentsMap.containsKey(updatedStudent.getId())) {
            throw new NotFoundException("Student not found with ID: " + updatedStudent.getId());
        }
        studentsMap.put(updatedStudent.getId(), updatedStudent);
    }
    /**
     * Deletes a student by their ID.
     *
     * @param studentId the ID of the student to delete
     * @throws NotFoundException if the student with the specified ID is not found
     */
    public void deleteStudent(int studentId) {
        if (!studentsMap.containsKey(studentId)) {
            throw new NotFoundException("Student not found with ID: " + studentId);
        }
        studentsMap.remove(studentId);
    }
    /**
     * Loads the students data from the JSON file.
     *
     * @throws IOException if an I/O error occurs
     */
    public void load() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File source = new File(STUDENTS_JSON);
        if (!source.exists()) {
            return; // If file doesn't exist, return without loading
        }

        Student[] studentsArray = mapper.readValue(source, Student[].class);
        studentsMap.clear();
        for (Student student : studentsArray) {
            studentsMap.put(student.getId(), student);
        }
    }
    /**
     * Saves the current students data to the JSON file.
     *
     * @throws IOException if an I/O error occurs
     */
    public void save() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ObjectWriter writer = mapper.writer(new DefaultPrettyPrinter());
        File destination = new File(STUDENTS_JSON);

        writer.writeValue(destination, studentsMap.values());
    }
    /**
     * Retrieves the total number of students.
     *
     * @return the number of students
     */
    public int getTotalStudents() {
        return studentsMap.size();
    }
}
