

package vucourse.vupay;

import java.util.Scanner;
public class VUPay {

    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        VUCourses[] courses = {
            new VUCourses("BSc. Software Engineering", "BSF", 900000),
            new VUCourses("BSc. Information Technology", "BIT", 750000),
            new VUCourses("BSc. Computer Science", "BCS", 800000),
            new VUCourses("BSc. Computer Engineering", "BCE", 950000)
        };

        System.out.print("Enter Module Code: ");
        String code = sc.nextLine();

        boolean found = false;
        for (VUCourses c : courses) {
            if (c.moduleCode.equalsIgnoreCase(code)) {
                c.displayCourse();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Wrong Module Code details");
        }
    }
}
