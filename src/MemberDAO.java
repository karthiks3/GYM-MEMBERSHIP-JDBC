import java.sql.*;

public class MemberDAO {

    // INSERT
    public void addMember(String name, int age, String phone, String plan, String join, String expiry) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO members(name, age, phone, plan, join_date, expiry_date) VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, phone);
            ps.setString(4, plan);
            ps.setString(5, join);
            ps.setString(6, expiry);
            ps.executeUpdate();
            System.out.println("Member Added Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public void viewMembers() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM members");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("member_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("plan")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updatePlan(int id, String plan) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE members SET plan=? WHERE member_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, plan);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Plan Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteMember(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM members WHERE member_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Member Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
