package dao;

import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.NotSupportedException;
import model.Staff;

import java.io.File;
import java.io.IOException;
import java.util.*;
/**
 * DAO class for managing staff members stored in a JSON file.
 */
public enum StaffDao {
    INSTANCE;

    private static final String STAFF_JSON = "path/to/your/staff.json";

    private HashMap<String, Staff> staffMembers = new HashMap<>();
    /**
     * Deletes a staff member by email.
     *
     * @param email the email of the staff member to be deleted
     * @throws NotFoundException if the staff member with the specified email is not found
     */
    public void delete(String email) {
        if (staffMembers.containsKey(email)) {
            staffMembers.remove(email);
        } else {
            throw new NotFoundException("Staff member with email '" + email + "' not found.");
        }
    }
    /**
     * Retrieves a paginated and sorted list of staff members.
     *
     * @param pageSize the number of staff members per page
     * @param pageNumber the page number to retrieve
     * @param sortBy the field to sort by (name, email, age, or salary)
     * @return a list of staff members for the specified page
     * @throws NotSupportedException if the sort field is not supported
     */
    public List<Staff> getStaffMembers(int pageSize, int pageNumber, String sortBy) {
        List<Staff> list = new ArrayList<>(staffMembers.values());

        if (sortBy == null || sortBy.isEmpty() || "name".equals(sortBy)) {
            list.sort(Comparator.comparing(Staff::getName));
        } else if ("email".equals(sortBy)) {
            list.sort(Comparator.comparing(Staff::getEmail));
        } else if ("age".equals(sortBy)) {
            list.sort(Comparator.comparingInt(Staff::getAge));
        } else if ("salary".equals(sortBy)) {
            list.sort(Comparator.comparingDouble(Staff::getSalary));
        } else {
            throw new NotSupportedException("Sort field not supported");
        }

        int fromIndex = pageSize * (pageNumber - 1);
        int toIndex = Math.min(fromIndex + pageSize, list.size());

        return list.subList(fromIndex, toIndex);
    }
    /**
     * Retrieves a staff member by email.
     *
     * @param email the email of the staff member to be retrieved
     * @return the staff member with the specified email
     * @throws NotFoundException if the staff member with the specified email is not found
     */
    public Staff getStaffMember(String email) {
        var staff = staffMembers.get(email);

        if (staff == null) {
            throw new NotFoundException("Staff member with email '" + email + "' not found!");
        }

        return staff;
    }
    /**
     * Loads staff members from the JSON file.
     *
     * @throws IOException if an I/O error occurs
     */
    public void load() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File source = new File(STAFF_JSON);
        Staff[] arr = mapper.readValue(source, Staff[].class);

        Arrays.stream(arr).forEach(staff -> staffMembers.put(staff.getEmail(), staff));
    }
    /**
     * Saves the current staff members to the JSON file.
     *
     * @throws IOException if an I/O error occurs
     */
    public void save() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ObjectWriter writer = mapper.writer(new DefaultPrettyPrinter());
        File destination = new File(STAFF_JSON);

        writer.writeValue(destination, staffMembers.values());
    }
    /**
     * Creates a new staff member.
     *
     * @param newStaff the new staff member to be created
     * @return the created staff member
     * @throws BadRequestException if a staff member with the specified email already exists
     */
    public Staff create(Staff newStaff) {
        if (staffMembers.containsKey(newStaff.getEmail())) {
            throw new BadRequestException("Staff member with email '" + newStaff.getEmail() + "' already exists.");
        }

        staffMembers.put(newStaff.getEmail(), newStaff);
        return newStaff;
    }
    /**
     * Updates an existing staff member.
     *
     * @param updated the updated staff member
     * @return the updated staff member
     * @throws NotFoundException if the staff member with the specified email is not found
     */
    public Staff update(Staff updated) {
        if (!staffMembers.containsKey(updated.getEmail())) {
            throw new NotFoundException("Staff member with email '" + updated.getEmail() + "' not found.");
        }

        staffMembers.put(updated.getEmail(), updated);
        return updated;
    }
    /**
     * Retrieves the total number of staff members.
     *
     * @return the number of staff members
     */
    public int getTotalStaffMembers() {
        return staffMembers.size();
    }
}
