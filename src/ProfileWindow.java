import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProfileWindow extends JPanel {

    ArrayList<String> Skills = new ArrayList<String>();
    static JPanel postsContainer;

    ProfileWindow() {
        this.setPreferredSize(new Dimension(1300, 1100));
        this.setLayout(new BorderLayout(0, 20));
        this.setBackground(new Color(0xe6e4e1));

        ImageIcon profilePicIcon;

        int profilePicSize = 0;

        if(LoginUserDetails.gender.equals("Male")){
            profilePicIcon = new ImageIcon("male-avatar.png");
            profilePicSize = 240;
        }
        else {
            profilePicIcon = new ImageIcon("female-avatar.png");
            profilePicSize = 220;

        }

        Image scaledProfilePic = profilePicIcon.getImage().getScaledInstance(profilePicSize, profilePicSize, Image.SCALE_SMOOTH);
        ImageIcon resizeLogoIcon = new ImageIcon(scaledProfilePic);

        JLabel profilePic = new JLabel();
        profilePic.setIcon(resizeLogoIcon);
        profilePic.setHorizontalAlignment(JLabel.CENTER);

        JPanel profileInfoContainer = new JPanel();
        profileInfoContainer.setPreferredSize(new Dimension(1300, 300));
        profileInfoContainer.setLayout(new BorderLayout());
        profileInfoContainer.setBackground(Color.white);
        profileInfoContainer.setOpaque(true);

        JPanel profilePicContainer = new JPanel();
        profilePicContainer.setPreferredSize(new Dimension(300, 0));
        profilePicContainer.setLayout(new BorderLayout());
        profilePicContainer.setOpaque(false);

        profilePicContainer.add(profilePic);

        JPanel nameAndBioContainer = new JPanel();
        nameAndBioContainer.setPreferredSize(new Dimension(500, 0));
        nameAndBioContainer.setLayout(new BorderLayout());
        nameAndBioContainer.setOpaque(false);

        JPanel fullNameContainer = new JPanel();
        fullNameContainer.setPreferredSize(new Dimension(0, 100));
        fullNameContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 60));
        fullNameContainer.setOpaque(false);

        JLabel fullName = new JLabel(LoginUserDetails.fullName);
        fullName.setFont(new Font("Open Sans", Font.BOLD, 30));

        fullNameContainer.add(fullName);

        JPanel userNameContainer = new JPanel();
        userNameContainer.setPreferredSize(new Dimension(0, 30));
        userNameContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        userNameContainer.setOpaque(false);

        JLabel userName = new JLabel(LoginUserDetails.userName);
        userName.setFont(new Font("Open Sans", Font.BOLD, 15));

        userNameContainer.add(userName);

        JPanel shortBioContainer = new JPanel();
        shortBioContainer.setPreferredSize(new Dimension(0, 170));
        shortBioContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        shortBioContainer.setOpaque(false);

        JTextArea shortBio = new JTextArea();
        shortBio.setPreferredSize(new Dimension(490, 100));
        shortBio.setLineWrap(true);
        shortBio.setWrapStyleWord(true);
        shortBio.setText(LoginUserDetails.shortBio);
        shortBio.setBorder(null);
        shortBio.setFont(new Font("Open Sans", Font.PLAIN, 15));
        shortBio.setBackground(Color.white);
        shortBio.setEditable(false);

        JButton addPost = new JButton("Add Post");
        addPost.setBorder(null);
        addPost.setFocusable(false);
        addPost.setPreferredSize(new Dimension(100, 40));
        addPost.setBackground(new Color(0x2d67e4));
        addPost.setForeground(Color.white);
        addPost.setFont(new Font("Open Sans", Font.PLAIN, 15));
        addPost.setCursor(new Cursor(Cursor.HAND_CURSOR));

        shortBioContainer.add(shortBio);
        shortBioContainer.add(addPost);

        nameAndBioContainer.add(fullNameContainer, BorderLayout.NORTH);
        nameAndBioContainer.add(userNameContainer, BorderLayout.CENTER);
        nameAndBioContainer.add(shortBioContainer, BorderLayout.SOUTH);

        JPanel moreDetailContainer = new JPanel();
        moreDetailContainer.setPreferredSize(new Dimension(500, 0));
        moreDetailContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        moreDetailContainer.setBorder(new MatteBorder(0, 1, 0, 0, new Color(0xe6e4e1)));
        moreDetailContainer.setOpaque(false);

        JPanel languageContainer = new JPanel();
        languageContainer.setPreferredSize(new Dimension(450, 50));
        languageContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        languageContainer.setOpaque(false);

        JLabel languageHeading = new JLabel("Language: ");
        languageHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel language = new JLabel(LoginUserDetails.language);
        language.setFont(new Font("Open Sans", Font.PLAIN, 17));

        languageContainer.add(languageHeading);
        languageContainer.add(language);

        JPanel ageContainer = new JPanel();
        ageContainer.setPreferredSize(new Dimension(450, 50));
        ageContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        ageContainer.setOpaque(false);

        JLabel ageHeading = new JLabel("Age: ");
        ageHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel age = new JLabel(LoginUserDetails.age);
        age.setFont(new Font("Open Sans", Font.PLAIN, 17));

        ageContainer.add(ageHeading);
        ageContainer.add(age);

        JPanel locationContainer = new JPanel();
        locationContainer.setPreferredSize(new Dimension(450, 50));
        locationContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        locationContainer.setOpaque(false);

        JLabel locationHeading = new JLabel("Location: ");
        locationHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel location = new JLabel(LoginUserDetails.location);
        location.setFont(new Font("Open Sans", Font.PLAIN, 17));

        locationContainer.add(locationHeading);
        locationContainer.add(location);

        JPanel communicationMethodContainer = new JPanel();
        communicationMethodContainer.setPreferredSize(new Dimension(450, 50));
        communicationMethodContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        communicationMethodContainer.setOpaque(false);

        JLabel communicationMethodHeading = new JLabel("Preferred C/M: ");
        communicationMethodHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel communicationMethod = new JLabel(LoginUserDetails.communicationMethod);
        communicationMethod.setFont(new Font("Open Sans", Font.PLAIN, 17));

        communicationMethodContainer.add(communicationMethodHeading);
        communicationMethodContainer.add(communicationMethod);

        JPanel genderContainer = new JPanel();
        genderContainer.setPreferredSize(new Dimension(450, 50));
        genderContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        genderContainer.setOpaque(false);

        JLabel genderHeading = new JLabel("Gender: ");
        genderHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel gender = new JLabel(LoginUserDetails.gender);
        gender.setFont(new Font("Open Sans", Font.PLAIN, 17));

        genderContainer.add(genderHeading);
        genderContainer.add(gender);

        moreDetailContainer.add(languageContainer);
        moreDetailContainer.add(ageContainer);
        moreDetailContainer.add(locationContainer);
        moreDetailContainer.add(communicationMethodContainer);
        moreDetailContainer.add(genderContainer);

        profileInfoContainer.add(profilePicContainer, BorderLayout.WEST);
        profileInfoContainer.add(nameAndBioContainer, BorderLayout.CENTER);
        profileInfoContainer.add(moreDetailContainer, BorderLayout.EAST);

        JPanel contactInfoAndSkillsContainer = new JPanel();
        contactInfoAndSkillsContainer.setPreferredSize(new Dimension(1300, 300));
        contactInfoAndSkillsContainer.setLayout(new BorderLayout());
        contactInfoAndSkillsContainer.setBackground(Color.white);


        JPanel contactInfoSide = new JPanel();
        contactInfoSide.setPreferredSize(new Dimension(650, 300));
        contactInfoSide.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 5));
        contactInfoSide.setOpaque(false);

        JLabel contactInfoHeading = new JLabel("Contact Info:");
        contactInfoHeading.setForeground(new Color(0x2d67e4));
        contactInfoHeading.setPreferredSize(new Dimension(600, 80));
        contactInfoHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel emailHeading = new JLabel("Email:");
        emailHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel email = new JLabel(LoginUserDetails.email);
        email.setPreferredSize(new Dimension(500, 50));
        email.setHorizontalAlignment(JLabel.LEFT);
        email.setFont(new Font("Open Sans", Font.PLAIN, 17));

        JLabel phoneNumberHeading = new JLabel("Phone Number:");
        phoneNumberHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel phoneNumber = new JLabel(LoginUserDetails.phoneNumber);
        phoneNumber.setPreferredSize(new Dimension(400, 50));
        phoneNumber.setHorizontalAlignment(JLabel.LEFT);
        phoneNumber.setFont(new Font("Open Sans", Font.PLAIN, 17));

        contactInfoSide.add(contactInfoHeading);
        contactInfoSide.add(emailHeading);
        contactInfoSide.add(email);
        contactInfoSide.add(phoneNumberHeading);
        contactInfoSide.add(phoneNumber);

        JPanel skillsSide = new JPanel();
        skillsSide.setPreferredSize(new Dimension(650, 300));
        skillsSide.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 5));
        skillsSide.setOpaque(false);

        JLabel skillHeading = new JLabel("Skills: ");
        skillHeading.setPreferredSize(new Dimension(600, 80));
        skillHeading.setFont(new Font("Open Sans", Font.BOLD, 17));
        skillHeading.setForeground(new Color(0x2d67e4));

        skillsSide.add(skillHeading);

        Skills.addAll(LoginUserDetails.skills);

        for (int i = 0; i < Skills.size(); i++) {

            JLabel skillLabel = new JLabel(Skills.get(i));
            skillLabel.setForeground(Color.white);
            skillLabel.setBackground(new Color(0x2d67e4));
            skillLabel.setBorder(new EmptyBorder(10, 20, 10, 20));
            skillLabel.setOpaque(true);

            skillsSide.add(skillLabel);
        }

        contactInfoAndSkillsContainer.add(contactInfoSide, BorderLayout.WEST);
        contactInfoAndSkillsContainer.add(skillsSide, BorderLayout.CENTER);

        postsContainer = new JPanel();
        postsContainer.setPreferredSize(new Dimension(1300, 900));
        postsContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        postsContainer.setBackground(Color.white);

        JPanel postsHeadingContainer = new JPanel();
        postsHeadingContainer.setPreferredSize(new Dimension(1300, 50));
        postsHeadingContainer.setLayout(new BorderLayout());
        postsHeadingContainer.setOpaque(false);

        JLabel postsHeading = new JLabel("Posts");
        postsHeading.setForeground(new Color(0x2d67e4));
        postsHeading.setFont(new Font("Open Sans", Font.BOLD, 17));
        postsHeading.setHorizontalAlignment(JLabel.CENTER);
        postsHeadingContainer.add(postsHeading);

        postsContainer.add(postsHeadingContainer);

        int totalPosts = refreshProfilePosts();

        if (totalPosts == 0) {
            JLabel noPostUpload = new JLabel("No Post Upload yet.");
            noPostUpload.setFont(new Font("Open Sans", Font.PLAIN, 20));
            postsContainer.add(noPostUpload);
            this.setPreferredSize(new Dimension(1300, 1200));
            postsContainer.setPreferredSize(new Dimension(1300, 600));
            this.revalidate();
            postsContainer.revalidate();
        } else {
            this.setPreferredSize(new Dimension(1300, 900 + (totalPosts * 200)));
            postsContainer.setPreferredSize(new Dimension(1300, 300 + totalPosts * 200));
            this.revalidate();
            postsContainer.revalidate();
        }

        this.add(profileInfoContainer, BorderLayout.NORTH);
        this.add(contactInfoAndSkillsContainer, BorderLayout.CENTER);
        this.add(postsContainer, BorderLayout.SOUTH);

        addPost.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddPostWindow();
            }
        });


    }

    static int refreshProfilePosts() {

        JDBCUtil jdbcUtil = new JDBCUtil();
        String query = "SELECT * FROM Posts WHERE Username = ?;";
        int countPosts = 0;

        try {
            Connection connection = jdbcUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, LoginUserDetails.userName);

            ResultSet resultSet = preparedStatement.executeQuery();


            while (resultSet.next()) {
                String username = resultSet.getString("Username");
                String description = resultSet.getString("Description");
                String skillsToShare = resultSet.getString("SkillsToShare");
                String skillsToLearn = resultSet.getString("SkillsToLearn");
                String location = resultSet.getString("Location");
                String createdAt = resultSet.getString("CreatedAt");

                ArrayList<String> skills = Utility.makeArrayListOfString(skillsToShare);

                createPost CreatePost = new createPost(username, description, location, createdAt, skills, skillsToLearn);
                postsContainer.add(CreatePost);

                countPosts++;

                postsContainer.revalidate();
                postsContainer.repaint();
            }

        } catch (Exception e) {
            System.err.println(e);
        }
        return countPosts;
    }
}
