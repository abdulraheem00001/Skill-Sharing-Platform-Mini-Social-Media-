import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.FontUIResource;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URI;
import java.util.ArrayList;

public class ViewProfileWindow extends JFrame {

    ArrayList<String> Skills = new ArrayList<String>();

    ViewProfileWindow(String FullName, String PhoneNumber, String UserName, String Email, String Age, String Gender, String Location, String skills, String ShortBio, String CommunicationMethod, String Language) {
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
//        this.setUndecorated(true);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 50));
        this.setBackground(new Color(0xe6e4e1));
        this.setResizable(false);

        ImageIcon logo = new ImageIcon("TradeMySkillLogo.png");
        this.setIconImage(logo.getImage());

        JPanel profileContainer = new JPanel();
        profileContainer.setPreferredSize(new Dimension(1200, 600));
        profileContainer.setLayout(new BorderLayout(0, 20));
        profileContainer.setOpaque(false);

        ImageIcon profilePicIcon;
        int profilePicSize = 0;

        if (Gender.equals("Male")) {
            profilePicIcon = new ImageIcon("male-avatar.png");
            profilePicSize = 240;
        } else {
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

        JLabel fullName = new JLabel(FullName);
        fullName.setFont(new Font("Open Sans", Font.BOLD, 30));

        fullNameContainer.add(fullName);

        JPanel userNameContainer = new JPanel();
        userNameContainer.setPreferredSize(new Dimension(0, 30));
        userNameContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        userNameContainer.setOpaque(false);

        JLabel userName = new JLabel(UserName);
        userName.setFont(new Font("Open Sans", Font.BOLD, 15));

        userNameContainer.add(userName);

        JPanel shortBioContainer = new JPanel();
        shortBioContainer.setPreferredSize(new Dimension(0, 170));
        shortBioContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        shortBioContainer.setOpaque(false);

        JTextArea shortBio = new JTextArea();
        shortBio.setPreferredSize(new Dimension(350, 100));
        shortBio.setLineWrap(true);
        shortBio.setWrapStyleWord(true);
        shortBio.setText(ShortBio);
        shortBio.setBorder(null);
        shortBio.setFont(new Font("Open Sans", Font.PLAIN, 15));
        shortBio.setBackground(Color.white);
        shortBio.setEditable(false);

        shortBioContainer.add(shortBio);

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

        JLabel language = new JLabel(Language);
        language.setFont(new Font("Open Sans", Font.PLAIN, 17));

        languageContainer.add(languageHeading);
        languageContainer.add(language);

        JPanel ageContainer = new JPanel();
        ageContainer.setPreferredSize(new Dimension(450, 50));
        ageContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        ageContainer.setOpaque(false);

        JLabel ageHeading = new JLabel("Age: ");
        ageHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel age = new JLabel(Age);
        age.setFont(new Font("Open Sans", Font.PLAIN, 17));

        ageContainer.add(ageHeading);
        ageContainer.add(age);

        JPanel locationContainer = new JPanel();
        locationContainer.setPreferredSize(new Dimension(450, 50));
        locationContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        locationContainer.setOpaque(false);

        JLabel locationHeading = new JLabel("Location: ");
        locationHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel location = new JLabel(Location);
        location.setFont(new Font("Open Sans", Font.PLAIN, 17));

        locationContainer.add(locationHeading);
        locationContainer.add(location);

        JPanel communicationMethodContainer = new JPanel();
        communicationMethodContainer.setPreferredSize(new Dimension(450, 50));
        communicationMethodContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        communicationMethodContainer.setOpaque(false);

        JLabel communicationMethodHeading = new JLabel("Preferred C/M: ");
        communicationMethodHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel communicationMethod = new JLabel(CommunicationMethod);
        communicationMethod.setFont(new Font("Open Sans", Font.PLAIN, 17));

        communicationMethodContainer.add(communicationMethodHeading);
        communicationMethodContainer.add(communicationMethod);

        JPanel genderContainer = new JPanel();
        genderContainer.setPreferredSize(new Dimension(450, 50));
        genderContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));
        genderContainer.setOpaque(false);

        JLabel genderHeading = new JLabel("Gender: ");
        genderHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel gender = new JLabel(Gender);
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

        JLabel email = new JLabel(Email);
        email.setPreferredSize(new Dimension(500, 50));
        email.setHorizontalAlignment(JLabel.LEFT);
        email.setFont(new Font("Open Sans", Font.PLAIN, 17));
        email.setToolTipText("Open in Gmail");
        email.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel phoneNumberHeading = new JLabel("Phone Number:");
        phoneNumberHeading.setFont(new Font("Open Sans", Font.BOLD, 17));

        JLabel phoneNumber = new JLabel("+92" + PhoneNumber);
        phoneNumber.setPreferredSize(new Dimension(400, 50));
        phoneNumber.setHorizontalAlignment(JLabel.LEFT);
        phoneNumber.setFont(new Font("Open Sans", Font.PLAIN, 17));
        phoneNumber.setToolTipText("Open in WhatsApp");
        phoneNumber.setCursor(new Cursor(Cursor.HAND_CURSOR));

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

        Skills.addAll(Utility.makeArrayListOfString(skills));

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

        profileContainer.add(profileInfoContainer, BorderLayout.NORTH);
        profileContainer.add(contactInfoAndSkillsContainer, BorderLayout.CENTER);

        this.add(profileContainer);
        this.setVisible(true);

        phoneNumber.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    URI whatsappURL = new URI("https://wa.me/92" + PhoneNumber);
                    Desktop.getDesktop().browse(whatsappURL);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                phoneNumber.setText("<html><u>+92" + PhoneNumber + "</u></html>");
                phoneNumber.setForeground(Color.blue);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                phoneNumber.setText("+92"+PhoneNumber);
                phoneNumber.setForeground(Color.black);
            }
        });
        email.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    URI gmailURL = new URI("https://mail.google.com/mail/?view=cm&fs=1&to="+Email+"&su=Hello&body=");
                    Desktop.getDesktop().browse(gmailURL);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                email.setText("<html><u>" + Email + "</u></html>");
                email.setForeground(Color.blue);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                email.setText(Email);
                email.setForeground(Color.black);
            }
        });
    }
}