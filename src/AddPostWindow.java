import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddPostWindow extends JFrame {

    AddPostWindow() {
        this.setTitle("Add Post");
        this.setSize(450, 450);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 20));

        ImageIcon logo = new ImageIcon("TradeMySkillLogo.png");
        this.setIconImage(logo.getImage());

        JPanel container = new JPanel();
        container.setPreferredSize(new Dimension(400, 370));
        container.setOpaque(false);
        this.add(container);

        JPanel skillLearnContainer = new JPanel();
        skillLearnContainer.setPreferredSize(new Dimension(350, 100));
        skillLearnContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 10));
        skillLearnContainer.setOpaque(false);
        container.add(skillLearnContainer);

        JLabel skillLearnLabel = new JLabel("Enter the skill want to learn: ");
        Utility.customizeLabel(skillLearnLabel, new Font("Arial", Font.BOLD, 17), Color.black);
        skillLearnContainer.add(skillLearnLabel);

        JTextField skillLearnField = new JTextField();
        Utility.customizeTextField(skillLearnField, 340, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 15), Color.black, Color.black);
        skillLearnContainer.add(skillLearnField);

        JPanel descriptionContainer = new JPanel();
        descriptionContainer.setPreferredSize(new Dimension(350, 200));
        descriptionContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 10));
        descriptionContainer.setOpaque(false);
        container.add(descriptionContainer);

        JLabel descriptionLabel = new JLabel("Enter description: ");
        Utility.customizeLabel(descriptionLabel, new Font("Arial", Font.BOLD, 17), Color.black);
        descriptionContainer.add(descriptionLabel);

        JTextArea descriptionArea = new JTextArea();
        Utility.customizeTextArea(descriptionArea, 340, 150, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 15), Color.black, Color.black);
        descriptionArea.setBorder(new CompoundBorder(new LineBorder(Color.gray, 1), new EmptyBorder(10, 10, 10, 10)));
        descriptionContainer.add(descriptionArea);

        JButton addPostBtn = new JButton("Upload Post");
        Utility.customizeBtn(addPostBtn, 130, 50, new Color(0x2d67e4), Color.white, new Font("Arial", Font.BOLD, 17), new Color(0x5f84d4), new Color(0x2d67e4));
        container.add(addPostBtn);

        this.setVisible(true);

        addPostBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!(skillLearnField.getText().isEmpty()||descriptionArea.getText().isEmpty())){
                    addPostDB(skillLearnField.getText(),descriptionArea.getText());
                    resetFields(skillLearnField,descriptionArea);
                }
                else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please fill in all required fields before proceeding.",
                            "Missing Information",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });

        this.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {

            }

            @Override
            public void windowClosing(WindowEvent e) {

            }

            @Override
            public void windowClosed(WindowEvent e) {
                ProfileWindow.postsContainer.removeAll();

                JPanel postsHeadingContainer = new JPanel();
                postsHeadingContainer.setPreferredSize(new Dimension(1300,50));
                postsHeadingContainer.setLayout(new BorderLayout());
                postsHeadingContainer.setOpaque(false);

                JLabel postsHeading = new JLabel("Posts");
                postsHeading.setForeground(new Color(0x2d67e4));
                postsHeading.setFont(new Font("Open Sans", Font.BOLD, 17));
                postsHeading.setHorizontalAlignment(JLabel.CENTER);
                postsHeadingContainer.add(postsHeading);

                ProfileWindow.postsContainer.add(postsHeadingContainer);
                ProfileWindow.refreshProfilePosts();

                TradeMySkillHomeWindow.postsContainer.removeAll();
                TradeMySkillHomeWindow.refreshHome();

            }

            @Override
            public void windowIconified(WindowEvent e) {

            }

            @Override
            public void windowDeiconified(WindowEvent e) {

            }

            @Override
            public void windowActivated(WindowEvent e) {

            }

            @Override
            public void windowDeactivated(WindowEvent e) {

            }
        });
    }

    void resetFields(JTextField textField, JTextArea textArea){
        textField.setText("");
        textArea.setText("");
    }

    void addPostDB(String skillLearn, String description) {

        JDBCUtil jdbcUtil = new JDBCUtil();
        String query = "INSERT INTO Posts(Username, Description, SkillsToShare, SkillsToLearn, Location) " + "VALUES (?, ?, ?, ?, ?)";

        String skills = LoginUserDetails.skills.get(0);
        for (int i = 1; i < LoginUserDetails.skills.size(); i++) {
            skills = skills + "," + LoginUserDetails.skills.get(i);
        }

        try {
            Connection connection = jdbcUtil.getConnection();

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, LoginUserDetails.userName);
            preparedStatement.setString(2, description);
            preparedStatement.setString(3, skills);
            preparedStatement.setString(4, skillLearn);
            preparedStatement.setString(5, LoginUserDetails.location);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Your post has been successfully uploaded!\nThank you for sharing your skills.",
                        "Post Uploaded Successfully", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "We encountered an issue while uploading your post.\nPlease try again later.",
                        "Post Upload Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}


