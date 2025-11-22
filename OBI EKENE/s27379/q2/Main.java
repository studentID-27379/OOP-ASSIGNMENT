package s27379.q2;

import java.util.Scanner;

public class Main {
    // Per assignment output rule — concatenated with student ID
    private static final String STUDENT_ID = "27379";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== School Management System Data Entry ===");

            System.out.print("Enter entity id (int > 0): ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter created date (e.g., 2025-11-21): ");
            String createdDate = sc.nextLine();

            System.out.print("Enter updated date (e.g., 2025-11-21): ");
            String updatedDate = sc.nextLine();

            System.out.print("School name: ");
            String schoolName = sc.nextLine();

            System.out.print("School address: ");
            String address = sc.nextLine();

            System.out.print("School phone (10 digits): ");
            String phone = sc.nextLine();

            System.out.print("School email: ");
            String email = sc.nextLine();

            System.out.print("Department name: ");
            String deptName = sc.nextLine();

            System.out.print("Department code (alphanumeric, >=3): ");
            String deptCode = sc.nextLine();

            System.out.print("Teacher name: ");
            String teacherName = sc.nextLine();

            System.out.print("Teacher subject: ");
            String subject = sc.nextLine();

            System.out.print("Teacher email: ");
            String teacherEmail = sc.nextLine();

            System.out.print("Teacher phone (10 digits): ");
            String teacherPhone = sc.nextLine();

            System.out.print("Student name: ");
            String studentName = sc.nextLine();

            System.out.print("Student roll number (>0): ");
            int rollNumber = Integer.parseInt(sc.nextLine());

            System.out.print("Student grade: ");
            String grade = sc.nextLine();

            System.out.print("Student contact number (10 digits): ");
            String studentContact = sc.nextLine();

            System.out.print("Course name: ");
            String courseName = sc.nextLine();

            System.out.print("Course code: ");
            String courseCode = sc.nextLine();

            System.out.print("Course credit hours (>0): ");
            int creditHours = Integer.parseInt(sc.nextLine());

            System.out.print("Exam name: ");
            String examName = sc.nextLine();

            System.out.print("Exam max marks (>0): ");
            int maxMarks = Integer.parseInt(sc.nextLine());

            System.out.print("Exam date: ");
            String examDate = sc.nextLine();

            System.out.print("Obtained marks (>=0): ");
            double obtainedMarks = Double.parseDouble(sc.nextLine());

            System.out.print("Remarks: ");
            String remarks = sc.nextLine();

            System.out.print("Tuition fee (>0): ");
            double tuitionFee = Double.parseDouble(sc.nextLine());

            System.out.print("Exam fee (>0): ");
            double examFee = Double.parseDouble(sc.nextLine());

            StudentRecord record = new StudentRecord(
                id, createdDate, updatedDate,
                schoolName, address, phone, email,
                deptName, deptCode,
                teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, studentContact,
                courseName, courseCode, creditHours,
                examName, maxMarks, examDate,
                obtainedMarks, remarks,
                tuitionFee, examFee
            );

            System.out.println("\n=== STUDENT & SCHOOL DETAILS ===");
            System.out.println("School: " + record.getSchoolName());
            System.out.println("Address: " + record.getAddress());
            System.out.println("School phone: " + record.getPhoneNumber());
            System.out.println("School email: " + record.getEmail());
            System.out.println("Department: " + record.getDepartmentName() + " (" + record.getDepartmentCode() + ")");
            System.out.println("Teacher: " + record.getTeacherName() + " - " + record.getSubject());
            System.out.println("Teacher contact: " + record.getTeacherEmail() + ", " + record.getPhone());
            System.out.println("Student: " + record.getStudentName() + " | Roll: " + record.getRollNumber() + " | Grade: " + record.getGrade() + " | Contact: " + record.getContactNumber());
            System.out.println("Course: " + record.getCourseName() + " (" + record.getCourseCode() + ") | Credits: " + record.getCreditHours());
            System.out.println("Exam: " + record.getExamName() + " | Max Marks: " + record.getMaxMarks() + " | Date: " + record.getExamDate());
            System.out.println("Obtained Marks: " + record.getObtainedMarks() + " | Remarks: " + record.getRemarks());
            System.out.println("Tuition Fee: " + record.getTuitionFee());
            System.out.println("Exam Fee: " + record.getExamFee());
            System.out.println("Total Fee: " + record.getTotalFee());

            double average = record.calculateAverageMarks();

            // Output rule: concatenate program output with student ID
            System.out.println("\nAverage marks (%): " + String.format("%.2f", average) + " | " + STUDENT_ID);

            sc.close();
        } catch (SchoolDataException sde) {
            System.err.println("Validation error: " + sde.getMessage() + " | " + STUDENT_ID);
        } catch (NumberFormatException nfe) {
            System.err.println("Invalid number format: " + nfe.getMessage() + " | " + STUDENT_ID);
        } catch (Exception ex) {
            System.err.println("Error: " + ex.getMessage() + " | " + STUDENT_ID);
        }
    }
}
