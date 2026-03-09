import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

public class LibraryManagementSystem {
    List<LibraryItem> allItemList=new ArrayList<>();
    List<User> allUserList = new ArrayList<>();
    List<Book> bookObjects = new ArrayList<>();
    List<Magazine> magazineObjects = new ArrayList<>();
    List<DVD> dvdObjects = new ArrayList<>();
    List<Student> studentObjects = new ArrayList<>();
    List<AcademicMember> academicObjects = new ArrayList<>();
    List<Guest> guestObjects = new ArrayList<>();


    public void itemObjectMaker(List<String[]> list) {
        /* method that generates items as objects of that type depending on what type they are
           and fills in the attributes according to the information it has*/
        for (String[] row : list) {
            if (row[0].equals("B")) {
                Book book = new Book(row[0],row[1], row[2], row[3], row[4], row[5]);
                bookObjects.add(book);

            } else if (row[0].equals("M")) {
                Magazine magazine = new Magazine(row[0],row[1], row[2], row[3], row[4], row[5]);
                magazineObjects.add(magazine);

            } else if (row[0].equals("D")) {
                DVD dvd = new DVD(row[0],row[1], row[2], row[3], row[4], row[5], row[6]);
                dvdObjects.add(dvd);
            }
        }
    }

    public void userObjectsMaker(List<String[]> list) {
        /* method that generates users as objects of that type depending on their type
           and fills in the attributes according to the information it has*/
        for (String[] row : list) {
            if (row[0].equals("S")) {
                Student student = new Student(row[0],row[1], row[2], row[3], row[4], row[5], row[6]);
                studentObjects.add(student);

            } else if (row[0].equals("A")) {
                AcademicMember academic = new AcademicMember(row[0],row[1], row[2], row[3], row[4], row[5], row[6]);
                academicObjects.add(academic);

            } else if (row[0].equals("G")) {
                Guest guest = new Guest(row[0],row[1], row[2], row[3], row[4]);
                guestObjects.add(guest);

            }
        }
    }

    private LibraryItem itemFinder(String keyWord, List<Book> bookList, List<Magazine> magazineList, List<DVD> dvdList) {
        /* method that finds and returns an object from the lists where the items are kept,
           based on the id information coming from the command line*/
        for (Book book : bookList) {
            if (book.getId().equals(keyWord)) {
                return book;
            }
        }
        for (Magazine magazine : magazineList) {
            if (magazine.getId().equals(keyWord)) {
                return magazine;
            }
        }
        for (DVD dvd : dvdList) {
            if (dvd.getId().equals(keyWord)) {
                return dvd;
            }
        }
        return null;
    }

    private User userFinder(String keyWord, List<Student> studentList, List<AcademicMember> academicList, List<Guest> guestList) {
        /* method that finds and returns a user from the lists where users are kept
           according to the id information coming from the command line*/
        for (Student student : studentList) {
            if (student.getId().equals(keyWord)) {
                return student;
            }
        }
        for (AcademicMember academic : academicList) {
            if (academic.getId().equals(keyWord)) {
                return academic;
            }
        }
        for (Guest guest : guestList) {
            if (guest.getId().equals(keyWord)) {
                return guest;
            }
        }
        return null;
    }
    public void commandParser(List<String[]> itemList, List<String[]> userList, List<String[]> commandList, String fileName) {
        /*It creates objects according to itemList and userList and
        controls which method will be executed by checking the commands.*/
        LocalDate currentDate=LocalDate.now();
        itemObjectMaker(itemList); // Creates item objects
        userObjectsMaker(userList);  // Creates user objects

        for (String[] commandRow : commandList) {
            if (commandRow[0].equals("borrow")) {
                String userid=commandRow[1];
                String itemid=commandRow[2];
                User user = userFinder(userid, studentObjects, academicObjects, guestObjects);
                LibraryItem item = itemFinder(itemid, bookObjects, magazineObjects, dvdObjects);
                user.borrowItem(user, item, commandRow, fileName,currentDate);
            }
            else if (commandRow[0].equals("return")) {
                String id=commandRow[1];
                User user = userFinder(id, studentObjects, academicObjects, guestObjects);
                LibraryItem item = itemFinder(commandRow[2], bookObjects, magazineObjects, dvdObjects);
                user.returnItem( item,fileName);
            }
            else if (commandRow[0].equals("pay")) {
                String id=commandRow[1];
                User user = userFinder(id, studentObjects, academicObjects, guestObjects);
                user.payPenalty(fileName);
            }
            else if(commandRow[0].equals("displayUsers")){
                displayUsers(fileName,studentObjects,academicObjects,guestObjects);
            }
            else if(commandRow[0].equals("displayItems")){
                displayItems(fileName,bookObjects,magazineObjects,dvdObjects);
            }
        }
    }
    public static void displayUsers(String fileName, List<Student> studentList, List<AcademicMember> academicList, List<Guest> guestList){
        //method that prints all users information sorted ascending based on their ID
        LibraryManagementSystem library = new LibraryManagementSystem();
        library.sortUsers(studentList,academicList,guestList);
        writeText(fileName,"");
        writeText(fileName,"");
        for (User user : library.allUserList){
            if(user.getTypeLetter().equals("S")){
                Student student = (Student) user;
                writeText(fileName,"------ User Information for "+student.getId()+" ------");
                writeText(fileName,"Name: "+student.getName()+" Phone: "+student.getPhoneNumber());
                writeText(fileName,"Faculty: "+student.getFaculty()+" Department: "+student.getDepartment()+" Grade: "+student.getGrade()+"th");
                if (student.getPenalty()>0){
                    writeText(fileName,"Penalty: "+student.getPenalty()+"$");
                }
                writeText(fileName,"");
            }
            else if(user.getTypeLetter().equals("A")){
                AcademicMember academic = (AcademicMember) user;
                writeText(fileName, "------ User Information for " + academic.getId() + " ------");
                writeText(fileName, "Name: " + academic.getTitle() + " " + academic.getName() + " Phone: " + academic.getPhoneNumber());
                writeText(fileName, "Faculty: "+academic.getFaculty()+" Department: "+academic.getDepartment());
                if (academic.getPenalty()>0){
                    writeText(fileName,"Penalty: "+academic.getPenalty()+"$");
                }
                writeText(fileName,"");
            }
            else if(user.getTypeLetter().equals("G")){
                Guest guest = (Guest) user;
                writeText(fileName,"------ User Information for " + guest.getId() + " ------");
                writeText(fileName,"Name: "+guest.getName()+" Phone: "+guest.getPhoneNumber());
                writeText(fileName,"Occupation: "+guest.getOccupation());
                if (guest.getPenalty()>0){
                    writeText(fileName,"Penalty: "+guest.getPenalty()+"$");
                }
                writeText(fileName,"");
            }
        }
    }

    public static void displayItems(String fileName,List<Book> bookList,List<Magazine> magazineList, List<DVD> dvdList){
        //method that prints all items information sorted ascending based on their ID
        LibraryManagementSystem library = new LibraryManagementSystem();
        library.sortItems(bookList,magazineList,dvdList);
        writeText(fileName,"");
        int i =0;
        for(LibraryItem item : library.allItemList){
            if(item.getTypeLetter().equals("B")){
                Book book = (Book) item;
                writeText(fileName,"------ Item Information for " + book.getId() + " ------");
                if(item.getStatus().equals("Available")){
                    writeText(fileName,"ID: "+book.getId()+" Name: "+book.getName()+" Status: "+book.getStatus());
                }else {
                    writeText(fileName,"ID: "+book.getId()+" Name: "+book.getName()+" Status: "+book.getStatus()+" Borrowed Date: "+book.getBorrowedDate()+" Borrowed by: "+book.getBorrowedBy());
                }
                writeText(fileName,"Author: "+book.getAuthor()+" Genre: "+book.getCategory());
                writeText(fileName,"");
            }
            else if (item.getTypeLetter().equals("M")){
                Magazine magazine = (Magazine) item;
                writeText(fileName,"------ Item Information for " + magazine.getId() + " ------");
                if(magazine.getStatus().equals("Available")){
                    writeText(fileName,"ID: "+magazine.getId()+" Name: "+magazine.getName()+" Status: "+magazine.getStatus());
                }else {
                    writeText(fileName,"ID: "+magazine.getId()+" Name: "+magazine.getName()+" Status: "+magazine.getStatus()+" Borrowed Date: "+magazine.getBorrowedDate()+" Borrowed by: "+magazine.getBorrowedBy());
                }
                writeText(fileName,"Publisher: "+magazine.getPublisher()+" Category: "+magazine.getCategory());
                writeText(fileName,"");
            }
            else if(item.getTypeLetter().equals("D")){
                DVD dvd = (DVD) item;
                i=i+1;
                writeText(fileName,"------ Item Information for " + dvd.getId() + " ------");
                if(dvd.getStatus().equals("Available")){
                    writeText(fileName,"ID: "+dvd.getId()+" Name: "+dvd.getName()+" Status: "+dvd.getStatus());
                }else {
                    writeText(fileName,"ID: "+dvd.getId()+" Name: "+dvd.getName()+" Status: "+dvd.getStatus()+" Borrowed Date: "+dvd.getBorrowedDate()+" Borrowed by: "+dvd.getBorrowedBy());
                }
                writeText(fileName,"Director: "+dvd.getDirector()+" Category: "+dvd.getCategory()+" Runtime: "+dvd.getRuntime());
                if (i<dvdList.size()){
                    writeText(fileName,"");
                }
            }
        }
    }
    public void sortUsers(List<Student> studentList,List<AcademicMember> academicList,List<Guest> guestList){
        //Sorts users by their IDs
        allUserList.addAll(studentList);
        allUserList.addAll(academicList);
        allUserList.addAll(guestList);
        allUserList.sort(Comparator.comparingInt(user -> Integer.parseInt(user.getId())));
    }
    public void sortItems(List<Book> bookList, List<Magazine> magazineList, List<DVD> dvdList){
        //Sorts items by their IDs
        allItemList.addAll(bookList);
        allItemList.addAll(magazineList);
        allItemList.addAll(dvdList);
        allItemList.sort(Comparator.comparingInt(item -> Integer.parseInt(item.getId())));
    }
    public static void writeText(String fileName, String text) {
        //method that prints the operations performed to a text file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}









