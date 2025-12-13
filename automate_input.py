
import pyautogui
import time

# A 5-second delay to allow you to focus on the terminal window
print("Starting automation in 5 seconds... Focus the terminal window now.")
time.sleep(5)

def type_and_enter(text, delay=0.5):
    """Types the given text and presses Enter."""
    pyautogui.typewrite(str(text))
    pyautogui.press('enter')
    time.sleep(delay)

def main():
    """Main function to run the automation script."""

    # 1. Add 3 Courses
    print("Automating: 1. Add Course")
    type_and_enter('1')
    # Course 1 (Online)
    type_and_enter('1') # Course Type: Online
    type_and_enter('101') # Course Code
    type_and_enter('Java Programming') # Title
    # Module 1
    type_and_enter('Intro to Java') # Module Name
    type_and_enter('10') # Module Duration
    type_and_enter('y') # Add another module?
    # Module 2
    type_and_enter('OOP Concepts') # Module Name
    type_and_enter('15') # Module Duration
    type_and_enter('n') # Add another module?
    # Session 1
    type_and_enter('Setup') # Session Topic
    type_and_enter('01/01/2025') # Session Date
    type_and_enter('y') # Add another session?
    # Session 2
    type_and_enter('Variables') # Session Topic
    type_and_enter('02/01/2025') # Session Date
    type_and_enter('n') # Add another session?
    type_and_enter('y') # Add another course?

    # Course 2 (In-person)
    type_and_enter('2') # Course Type: In-person
    type_and_enter('202') # Course Code
    type_and_enter('Python for Data Science') # Title
    # Module 1
    type_and_enter('Pandas') # Module Name
    type_and_enter('20') # Module Duration
    type_and_enter('y') # Add another module?
    # Module 2
    type_and_enter('Numpy') # Module Name
    type_and_enter('15') # Module Duration
    type_and_enter('n') # Add another module?
    # Session 1
    type_and_enter('DataFrames') # Session Topic
    type_and_enter('03/01/2025') # Session Date
    type_and_enter('y') # Add another session?
    # Session 2
    type_and_enter('Arrays') # Session Topic
    type_and_enter('04/01/2025') # Session Date
    type_and_enter('n') # Add another session?
    type_and_enter('New York') # Location
    type_and_enter('y') # Add another course?

    # Course 3 (In-person)
    type_and_enter('2') # Course Type: In-person
    type_and_enter('303') # Course Code
    type_and_enter('Web Development') # Title
    # Module 1
    type_and_enter('HTML') # Module Name
    type_and_enter('10') # Module Duration
    type_and_enter('y') # Add another module?
    # Module 2
    type_and_enter('CSS') # Module Name
    type_and_enter('10') # Module Duration
    type_and_enter('n') # Add another module?
    # Session 1
    type_and_enter('Structure') # Session Topic
    type_and_enter('05/01/2025') # Session Date
    type_and_enter('y') # Add another session?
    # Session 2
    type_and_enter('Styling') # Session Topic
    type_and_enter('06/01/2025') # Session Date
    type_and_enter('n') # Add another session?
    type_and_enter('London') # Location
    type_and_enter('n') # Add another course?

    # 2. View Courses List
    print("Automating: 2. View Courses List")
    type_and_enter('2')
    time.sleep(2)

    # 3. Search Course by Name
    print("Automating: 3. Search Course by Name")
    type_and_enter('3')
    type_and_enter('Java Programming')
    time.sleep(2)

    # 4. Search Course by Course Code
    print("Automating: 4. Search Course by Course Code")
    type_and_enter('4')
    type_and_enter('202')
    time.sleep(2)

    # 5. Delete Course by Course Code
    print("Automating: 5. Delete Course and Verify")
    type_and_enter('5')
    type_and_enter('303') # Delete "Web Development"
    time.sleep(1)
    print("--> Verifying Deletion by viewing course list")
    type_and_enter('2') # Display courses to verify deletion
    time.sleep(2)


    # 6. Add 3 Trainers
    print("Automating: 6. Add Trainer")
    type_and_enter('6')
    # Trainer 1
    type_and_enter('John Doe') # Name
    type_and_enter('1') # ID
    type_and_enter('Java')
    type_and_enter('Spring')
    type_and_enter('Hibernate')
    type_and_enter('0') # Done with expertise
    type_and_enter('y') # Add another trainer?

    # Trainer 2
    type_and_enter('Jane Smith') # Name
    type_and_enter('2') # ID
    type_and_enter('Python')
    type_and_enter('Pandas')
    type_and_enter('Scikit-learn')
    type_and_enter('0') # Done with expertise
    type_and_enter('y') # Add another trainer?

    # Trainer 3
    type_and_enter('Peter Jones') # Name
    type_and_enter('3') # ID
    type_and_enter('HTML')
    type_and_enter('CSS')
    type_and_enter('JavaScript')
    type_and_enter('0') # Done with expertise
    type_and_enter('n') # Add another trainer?

    # 7. Display Trainer
    print("Automating: 7. Display Trainer")
    type_and_enter('7')
    time.sleep(2)

    # 8. Search Trainer By ID
    print("Automating: 8. Search Trainer By ID")
    type_and_enter('8')
    type_and_enter('1')
    time.sleep(2)

    # 9. Search Trainer By Name
    print("Automating: 9. Search Trainer By Name")
    type_and_enter('9')
    type_and_enter('Jane Smith')
    time.sleep(2)

    # 10. Delete Trainer By ID
    print("Automating: 10. Delete Trainer and Verify")
    type_and_enter('10')
    type_and_enter('3') # Delete Peter Jones
    time.sleep(1)
    print("--> Verifying Deletion by viewing trainer list")
    type_and_enter('7') # Display trainers to verify
    time.sleep(2)

    # 11. Add 3 Students
    print("Automating: 11. Add Student")
    type_and_enter('11')
    # Student 1
    type_and_enter('Alice') # Name
    type_and_enter('11') # ID
    type_and_enter('Programming')
    type_and_enter('Problem Solving')
    type_and_enter('Algorithms')
    type_and_enter('0') # Done with skills
    type_and_enter('y') # Add another student?

    # Student 2
    type_and_enter('Bob') # Name
    type_and_enter('22') # ID
    type_and_enter('Data Analysis')
    type_and_enter('Statistics')
    type_and_enter('SQL')
    type_and_enter('0') # Done with skills
    type_and_enter('y') # Add another student?

    # Student 3
    type_and_enter('Charlie') # Name
    type_and_enter('33') # ID
    type_and_enter('Web Design')
    type_and_enter('UI/UX')
    type_and_enter('Photoshop')
    type_and_enter('0') # Done with skills
    type_and_enter('n') # Add another student?

    # 12. Display Student
    print("Automating: 12. Display Student")
    type_and_enter('12')
    time.sleep(2)

    # 13. Search Student By ID
    print("Automating: 13. Search Student By ID")
    type_and_enter('13')
    type_and_enter('11')
    time.sleep(2)

    # 14. Search Student By Name
    print("Automating: 14. Search Student By Name")
    type_and_enter('14')
    type_and_enter('Bob')
    time.sleep(2)

    # 15. Delete Student By ID
    print("Automating: 15. Delete Student and Verify")
    type_and_enter('15')
    type_and_enter('33') # Delete Charlie
    time.sleep(1)
    print("--> Verifying Deletion by viewing student list")
    type_and_enter('12') # Display students to verify
    time.sleep(2)


    # 16. Add 4 Enrollments
    print("Automating: 16. Add Enrollment")
    type_and_enter('16')
    # Enrollment 1
    type_and_enter('1001') # Enrollment ID
    type_and_enter('11') # Student ID
    type_and_enter('101') # Course Code
    type_and_enter('y') # Add another enrollment?

    # Enrollment 2
    type_and_enter('1002') # Enrollment ID
    type_and_enter('22') # Student ID
    type_and_enter('202') # Course Code
    type_and_enter('y') # Add another enrollment?

    # Enrollment 3
    type_and_enter('1003') # Enrollment ID
    type_and_enter('11') # Student ID
    type_and_enter('202') # Course Code
    type_and_enter('y') # Add another enrollment?
    
    # Enrollment 4
    type_and_enter('1004') # Enrollment ID
    type_and_enter('22') # Student ID
    type_and_enter('101') # Course Code
    type_and_enter('n') # Add another enrollment?

    # 17. Display Enrollment
    print("Automating: 17. Display Enrollment")
    type_and_enter('17')
    time.sleep(2)

    # 18. Search Enrollment By ID
    print("Automating: 18. Search Enrollment By ID")
    type_and_enter('18')
    type_and_enter('1001')
    time.sleep(2)

    # 19. Delete Enrollment By ID
    print("Automating: 19. Delete Enrollment and Verify")
    type_and_enter('19')
    type_and_enter('1003')
    time.sleep(1)
    print("--> Verifying Deletion by viewing enrollment list")
    type_and_enter('17') # Display enrollments to verify
    time.sleep(2)

    # 20. Update Grades By ID
    print("Automating: 20. Update Grades By ID")
    type_and_enter('20')
    # Grade 1
    type_and_enter('1001') # Enrollment ID
    type_and_enter('95') # Grade
    type_and_enter('y') # Update another grade?

    # Grade 2
    type_and_enter('1002') # Enrollment ID
    type_and_enter('88') # Grade
    type_and_enter('n') # Update another grade?
    
    # Final check of enrollments
    print("Final check of enrollments with grades")
    type_and_enter('17')
    time.sleep(3)

    # --- Exception Handling Tests ---
    print("\n--- Starting Exception Handling Tests ---")

    # Test InvalidCourseCode Exception
    print("Testing: InvalidCourseCode Exception")
    type_and_enter('4') # Search Course
    type_and_enter('999') # Non-existent course code
    time.sleep(2)

    # Test StudentNotFound Exception
    print("Testing: StudentNotFound Exception")
    type_and_enter('16') # Add Enrollment
    type_and_enter('1005') # New Enrollment ID
    type_and_enter('999') # Non-existent student ID
    type_and_enter('n') # Don't add another
    time.sleep(2)

    # Test EnrollmentAlreadyExistsException (Case 1: Duplicate Enrollment ID)
    print("Testing: EnrollmentAlreadyExistsException (Case 1: Duplicate Enrollment ID)")
    type_and_enter('16') # Add Enrollment
    type_and_enter('1001') # Existing Enrollment ID
    # Exception should be thrown here
    type_and_enter('n') # Exit from the "Add another" prompt for this menu item
    time.sleep(2)

    # Test EnrollmentAlreadyExistsException (Case 2: Duplicate Student+Course)
    print("Testing: EnrollmentAlreadyExistsException (Case 2: Duplicate Student+Course)")
    type_and_enter('16') # Add Enrollment
    type_and_enter('1006') # New, unique enrollment ID
    type_and_enter('11')  # Existing Student ID from enrollment 1001
    type_and_enter('101') # Existing Course Code from enrollment 1001
    # Exception should be thrown here
    type_and_enter('n') # Exit from the "Add another" prompt for this menu item
    time.sleep(2)


    # Test InvalidGradeException
    print("Testing: InvalidGradeException")
    type_and_enter('20') # Update Grade
    type_and_enter('1001') # Enrollment ID
    type_and_enter('110') # Invalid grade
    type_and_enter('n') # Don't update another
    time.sleep(2)

    # 0. Exit
    print("Automating: 0. Exit")
    type_and_enter('0')

    print("Automation script finished.")

if __name__ == "__main__":
    main()
