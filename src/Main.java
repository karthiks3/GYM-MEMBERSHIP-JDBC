import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MemberDAO dao = new MemberDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Member\n2.View Members\n3.Update Plan\n4.Delete Member\n5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    dao.addMember("Rahul", 22, "9876543210", "Monthly", "2026-02-01", "2026-03-01");
                    break;
                case 2:
                    dao.viewMembers();
                    break;
                case 3:
                    dao.updatePlan(1, "Yearly");
                    break;
                case 4:
                    dao.deleteMember(1);
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }
}
