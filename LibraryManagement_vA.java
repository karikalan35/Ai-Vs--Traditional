import java.util.Scanner;


public class LibraryManagement_vA {

    class Student {

        String id;
        String name;
        String email;

        Book borrowedBooks[] = new Book[3];

        int borrowedCount = 0;

        Student(String id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }

        boolean borrowBook(Book book) {

            if (borrowedCount < 3) {

                borrowedBooks[borrowedCount] = book;
                borrowedCount++;

                return true;
            }

            return false;
        }



        boolean returnBook(String bookId) {

            for (int i = 0; i < borrowedCount; i++) {

                if (borrowedBooks[i].id.equals(bookId)) {

                    for (int j = i; j < borrowedCount - 1; j++) {

                        borrowedBooks[j] = borrowedBooks[j + 1];

                    }

                    borrowedBooks[borrowedCount - 1] = null;

                    borrowedCount--;

                    return true;

                }

            }
            return false;

        }

        void displayStudent() {


            System.out.println( "Student ID: " + id );
            System.out.println( "Name: " + name);
            System.out.println( "Email: " + email);
            System.out.println("Borrowed Books:");

            if (borrowedCount == 0) {
                System.out.println("No books borrowed");
            }
            else {
                for (int i = 0; i < borrowedCount; i++) {
                    System.out.println("- " + borrowedBooks[i].title);
                }
            }
        }
    }
    class Book {
        String id;
        String title;
        String author;

        int totalCopies;
        int availableCopies;

        Book(String id, String title, String author, int copies) {

            this.id = id;
            this.title = title;
            this.author = author;

            totalCopies = copies;
            availableCopies = copies;

        }

        void displayBook() {

            System.out.println("Book ID: " + id );
            System.out.println(" Title: " + title );
            System.out.println(" Author: " + author );
            System.out.println(" Available: " + availableCopies + "/" + totalCopies);
        }
    }

    class Library {

        Book books[] = new Book[100];
        Student students[] = new Student[100];
        int bookCount = 0;
        int studentCount = 0;

        void addBook(Book book) {

            books[bookCount] = book;

            bookCount++;

        }

        void addStudent(Student student) {
            students[studentCount] = student;
            studentCount++;
        }

        Book searchBook(String id) {

            for (int i = 0; i < bookCount; i++) {
                if (books[i].id.equals(id)) {
                    return books[i];
                }

            }
            return null;
        }

        Student searchStudent(String id) {

            for (int i = 0; i < studentCount; i++) {

                if (students[i].id.equals(id)) {
                  return students[i];
                }

            }
            return null;

        }

      void borrowBook(String studentId, String bookId) {

            Student student = searchStudent(studentId);

            Book book = searchBook(bookId);

            if (student == null || book == null) {

                System.out.println("Student or Book not found");

                return;

            }

            if (book.availableCopies > 0) {

                if (student.borrowBook(book)) {

                    book.availableCopies--;

                    System.out.println("Book borrowed successfully");

                }
                else {

                    System.out.println(
                            "Student can borrow maximum 3 books"
                    );

                }

            }
            else {

                System.out.println("Book not available");
            }

        }

        void returnBook(String studentId, String bookId) {

            Student student = searchStudent(studentId);

            Book book = searchBook(bookId);


            if (student != null && book != null) {

                if (student.returnBook(bookId)) {

                    book.availableCopies++;

                    System.out.println(
                            "Book returned successfully"
                    );

                }
                else {

                    System.out.println(
                            "Book was not borrowed"
                    );
                }

            }

        }

        void viewBooks() {

            System.out.println("\n--- Book List ---");

            for (int i = 0; i < bookCount; i++) {

                books[i].displayBook();

            }

        }


        void viewStudents() {

            System.out.println("\n--- Student List ---");

            for (int i = 0; i < studentCount; i++) {

                students[i].displayStudent();

            }

        }

    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

     LibraryManagement_vA system =
                new LibraryManagement_vA();

        Library library =
                system.new Library();

        while(true) {

            System.out.println("\n===== Library Management =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Student");
            System.out.println("3. View Books");
            System.out.println("4. View Students");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();
            input.nextLine();

            if(choice == 1) {

                System.out.print("Book ID: ");
                String id = input.nextLine();

                System.out.print("Title: ");
                String title = input.nextLine();

                System.out.print("Author: ");
                String author = input.nextLine();

                System.out.print("Copies: ");
                int copies = input.nextInt();

                input.nextLine();

                Book book =  system.new Book(id,title,author,copies);

                library.addBook(book);

                System.out.println("Book Added");

            }

            else if(choice == 2) {

                System.out.print("Student ID: ");
                String id = input.nextLine();

                System.out.print("Name: ");
                String name = input.nextLine();

                System.out.print("Email: ");
                String email = input.nextLine();

                Student student = system.new Student(id,name,email);
                library.addStudent(student);

                System.out.println("Student Added succesfully");
            }

            else if(choice == 3) {

                library.viewBooks();

            }

            else if(choice == 4) {

                library.viewStudents();

            }

            else if(choice == 5) {

                System.out.print("Student ID: ");
                String sid = input.nextLine();

                System.out.print("Book ID: ");
                String bid = input.nextLine();

                library.borrowBook(sid,bid);

            }


            else if(choice == 6) {

                System.out.print("Student ID: ");
                String sid = input.nextLine();

                System.out.print("Book ID: ");
                String bid = input.nextLine();

                library.returnBook(sid,bid);

            }

            else if(choice == 7) {

                System.out.println("Program Ended");
                break;

            }

            else {
                System.out.println("Invalid Choice");
            }

        }

    }
}