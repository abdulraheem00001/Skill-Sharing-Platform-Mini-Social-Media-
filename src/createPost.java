import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class createPost extends JPanel {

    createPost(String username, String description, String location, String time, ArrayList<String> skillsToShare, String skillToLearn) {
        this.setPreferredSize(new Dimension(600, 320));
        this.setBackground(new Color(0xe6e4e1));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        Font titleFont = new Font("Arial", Font.BOLD, 16);
        Font contentFont = new Font("Arial", Font.PLAIN, 14);

        JPanel usernamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 20));
        usernamePanel.setOpaque(false);
        usernamePanel.setPreferredSize(new Dimension(400, 50));
        JLabel usernameContent = new JLabel(username);
        usernameContent.setFont(new Font("Arial", Font.BOLD, 20));
        usernamePanel.add(usernameContent);
        this.add(usernamePanel);

        JPanel descriptionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        descriptionPanel.setOpaque(false);
        JLabel descriptionContent = new JLabel(description);
        descriptionContent.setFont(contentFont);
        descriptionPanel.add(descriptionContent);
        this.add(descriptionPanel);

        JPanel skillsToSharePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        skillsToSharePanel.setOpaque(false);
        JLabel skillsLabel = new JLabel("Skills to share:");
        skillsLabel.setFont(titleFont);
        skillsLabel.setForeground(new Color(0x333333));
        skillsToSharePanel.add(skillsLabel);


        for (int i = 0; i < skillsToShare.size(); i++) {
            JLabel skillLabel = new JLabel(skillsToShare.get(i));
            skillLabel.setForeground(Color.white);
            skillLabel.setBackground(new Color(0x2d67e4));
            skillLabel.setBorder(new EmptyBorder(10, 20, 10, 20));
            skillLabel.setOpaque(true);
            skillsToSharePanel.add(skillLabel);
        }

        this.add(skillsToSharePanel);

        JPanel skillToLearnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        skillToLearnPanel.setOpaque(false);
        skillToLearnPanel.setPreferredSize(new Dimension(450, 50));
        JLabel learnLabel = new JLabel("Skill to learn:");
        learnLabel.setFont(titleFont);
        learnLabel.setForeground(new Color(0x333333));

        JLabel learnContent = new JLabel(skillToLearn);
        learnContent.setForeground(Color.white);
        learnContent.setBackground(new Color(0x2d67e4));
        learnContent.setBorder(new EmptyBorder(10, 20, 10, 20));
        learnContent.setOpaque(true);
        learnContent.setFont(contentFont);
        skillToLearnPanel.add(learnLabel);
        skillToLearnPanel.add(learnContent);
        this.add(skillToLearnPanel);

        JPanel postBottomContainer = new JPanel();
        postBottomContainer.setPreferredSize(new Dimension(600, 100));
        postBottomContainer.setLayout(new BorderLayout(10, 0));
        postBottomContainer.setOpaque(false);

        JPanel postBottomLeft = new JPanel();
        postBottomLeft.setPreferredSize(new Dimension(250, 80));
        postBottomLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        postBottomLeft.setOpaque(false);

        JPanel locationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        locationPanel.setPreferredSize(new Dimension(200, 25));
        locationPanel.setOpaque(false);

        JLabel locationContent = new JLabel(location);
        locationContent.setFont(contentFont);
        locationPanel.add(locationContent);
        postBottomLeft.add(locationPanel);

        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        timePanel.setPreferredSize(new Dimension(200, 25));
        timePanel.setOpaque(false);
        timePanel.setBackground(Color.red);
        JLabel timeContent = new JLabel(time);
        timeContent.setFont(contentFont);
        timePanel.add(timeContent);
        postBottomLeft.add(timePanel);

        JPanel postBottomRight = new JPanel();
        postBottomRight.setPreferredSize(new Dimension(300, 80));
        postBottomRight.setOpaque(false);
        postBottomRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 40, 20));

        JButton viewProfile = new JButton("view profile");
        viewProfile.setForeground(Color.white);
        viewProfile.setFocusable(false);
        viewProfile.setBackground(new Color(0x2d67e4));
        viewProfile.setBorder(null);
        viewProfile.setPreferredSize(new Dimension(100, 40));
        viewProfile.setActionCommand(username);
        viewProfile.setCursor(new Cursor(Cursor.HAND_CURSOR));

        postBottomRight.add(viewProfile);

        postBottomContainer.add(postBottomLeft, BorderLayout.WEST);
        postBottomContainer.add(postBottomRight, BorderLayout.CENTER);

        this.add(postBottomContainer);

        viewProfile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                refreshViewProfileWindow(viewProfile.getActionCommand());

            }
        });
    }

    void refreshViewProfileWindow(String username) {

        JDBCUtil jdbcUtil = new JDBCUtil();
        String query = "SELECT * FROM users WHERE Username = ?;";

        try {
            Connection connection = jdbcUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, username);

            ResultSet resultSet = preparedStatement.executeQuery();


            while (resultSet.next()) {

                ViewProfileWindow viewProfileWindow = new ViewProfileWindow(
                        resultSet.getString("fullName"),
                        resultSet.getString("phoneNumber"),
                        resultSet.getString("userName"),
                        resultSet.getString("email"),
                        resultSet.getString("age"),
                        resultSet.getString("gender"),
                        resultSet.getString("location"),
                        resultSet.getString("skills"),
                        resultSet.getString("shortBio"),
                        resultSet.getString("communicationMethod"),
                        resultSet.getString("language")
                );
            }

        } catch (Exception e) {
            System.err.println(e);
        }
    }

}
