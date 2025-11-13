import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class RegisterWindow extends JPanel {

    ArrayList<String> Skills = new ArrayList<String>();
    JButton loginBtn;

    RegisterWindow() {
        this.setBackground(Color.white);
        this.setPreferredSize(new Dimension(600, 1700));
        this.setLayout(new GridBagLayout());

        JPanel registerForm = new JPanel();
        registerForm.setPreferredSize(new Dimension(450, 1600));
        registerForm.setLayout(new BorderLayout());
//        registerForm.setBackground(Color.yellow);
        registerForm.setOpaque(false);

        JLabel title = new JLabel("Register");
        title.setForeground(Color.black);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setPreferredSize(new Dimension(400, 100));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel textFieldsContainer = new JPanel();
//        textFieldsContainer.setBackground(Color.red);
        textFieldsContainer.setPreferredSize(new Dimension(400, 1300));
        textFieldsContainer.setOpaque(false);

        JPanel fullNameContainer = new JPanel();
        fullNameContainer.setPreferredSize(new Dimension(410, 80));
//        fullNameContainer.setBackground(Color.pink);
        fullNameContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        fullNameContainer.setOpaque(false);

        JLabel fullNameLabel = new JLabel("Full Name:");
        Utility.customizeLabel(fullNameLabel, new Font("Arial", Font.BOLD, 15), Color.black);


        JTextField fullNameField = new JTextField();
        Utility.customizeTextField(fullNameField, 400, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);

        fullNameContainer.add(fullNameLabel);
        fullNameContainer.add(fullNameField);

        JPanel userNameContainer = new JPanel();
        userNameContainer.setPreferredSize(new Dimension(410, 80));
//        userNameContainer.setBackground(Color.pink);
        userNameContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        userNameContainer.setOpaque(false);

        JLabel userNameLabel = new JLabel("Username:");
        Utility.customizeLabel(userNameLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JTextField userNameField = new JTextField();
        Utility.customizeTextField(userNameField, 400, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);

        userNameContainer.add(userNameLabel);
        userNameContainer.add(userNameField);

        JPanel emailContainer = new JPanel();
        emailContainer.setPreferredSize(new Dimension(410, 80));
//        emailContainer.setBackground(Color.pink);
        emailContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        emailContainer.setOpaque(false);

        JLabel emailLabel = new JLabel("Email:");
        Utility.customizeLabel(emailLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JTextField emailField = new JTextField();
        Utility.customizeTextField(emailField, 400, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);

        emailContainer.add(emailLabel);
        emailContainer.add(emailField);

        JPanel passwordContainer = new JPanel();
        passwordContainer.setPreferredSize(new Dimension(410, 80));
//        passwordContainer.setBackground(Color.pink);
        passwordContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        passwordContainer.setOpaque(false);

        JLabel passwordLabel = new JLabel("Password:");
        Utility.customizeLabel(passwordLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JTextField passwordField = new JTextField();
        Utility.customizeTextField(passwordField, 400, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);

        passwordContainer.add(passwordLabel);
        passwordContainer.add(passwordField);

        JPanel ageContainer = new JPanel();
        ageContainer.setPreferredSize(new Dimension(410, 80));
//        ageContainer.setBackground(Color.pink);
        ageContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        ageContainer.setOpaque(false);

        JLabel ageLabel = new JLabel("Age:");
        Utility.customizeLabel(ageLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JTextField ageField = new JTextField();
        Utility.customizeTextField(ageField, 400, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);

        ageField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char input = e.getKeyChar();
                if (!Character.isDigit(input) && !Character.isISOControl(input)) {
                    e.consume();
                    JOptionPane.showMessageDialog(null, "Only numbers are allowed", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        ageContainer.add(ageLabel);
        ageContainer.add(ageField);

        JPanel phoneNumberContainer = new JPanel();
        phoneNumberContainer.setPreferredSize(new Dimension(410, 100));
        phoneNumberContainer.setOpaque(false);
        phoneNumberContainer.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        Utility.customizeLabel(phoneNumberLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JTextField phoneNumberField = new JTextField();
        Utility.customizeTextField(phoneNumberField, 400, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);
        maximumTextFieldEntries(phoneNumberField, 11);

        phoneNumberField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char input = e.getKeyChar();
                if (!Character.isDigit(input) && !Character.isISOControl(input)) {
                    e.consume();
                    JOptionPane.showMessageDialog(null, "Only numbers are allowed", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        phoneNumberContainer.add(phoneNumberLabel);
        phoneNumberContainer.add(phoneNumberField);

        JPanel genderContainer = new JPanel();
        genderContainer.setPreferredSize(new Dimension(410, 60));
//        genderContainer.setBackground(Color.pink);
        genderContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        genderContainer.setOpaque(false);

        JLabel genderLabel = new JLabel("Gender:");
        Utility.customizeLabel(genderLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JRadioButton maleRadioBtn = new JRadioButton("Male");
        maleRadioBtn.setFocusable(false);
        maleRadioBtn.setOpaque(false);
        maleRadioBtn.setForeground(Color.black);
        maleRadioBtn.setActionCommand("Male");
        JRadioButton femaleRadioBtn = new JRadioButton("Female");
        femaleRadioBtn.setFocusable(false);
        femaleRadioBtn.setOpaque(false);
        femaleRadioBtn.setActionCommand("Female");
        femaleRadioBtn.setForeground(Color.black);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadioBtn);
        genderGroup.add(femaleRadioBtn);

        genderContainer.add(genderLabel);
        genderContainer.add(maleRadioBtn);
        genderContainer.add(femaleRadioBtn);

        JPanel locationContainer = new JPanel();
        locationContainer.setPreferredSize(new Dimension(410, 100));
//        locationContainer.setBackground(Color.pink);
        locationContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        locationContainer.setOpaque(false);

        JLabel locationLabel = new JLabel("Select Location:");
        Utility.customizeLabel(locationLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        String[] pakistanLocations = {
                "select",
                "Abbottabad, Pakistan",
                "Bannu, Pakistan",
                "Bahawalpur, Pakistan",
                "Chiniot, Pakistan",
                "Chitral, Pakistan",
                "Dera Ghazi Khan, Pakistan",
                "Dera Ismail Khan, Pakistan",
                "Faisalabad, Pakistan",
                "Gujranwala, Pakistan",
                "Gujrat, Pakistan",
                "Gwadar, Pakistan",
                "Hyderabad, Pakistan",
                "Hunza, Pakistan",
                "Islamabad, Pakistan",
                "Jhang, Pakistan",
                "Jhelum, Pakistan",
                "Karachi, Pakistan",
                "Kasur, Pakistan",
                "Kohat, Pakistan",
                "Khairpur, Pakistan",
                "Lahore, Pakistan",
                "Larkana, Pakistan",
                "Mansehra, Pakistan",
                "Mardan, Pakistan",
                "Mirpur, Pakistan",
                "Multan, Pakistan",
                "Mingora, Pakistan",
                "Murree, Pakistan",
                "Muzaffargarh, Pakistan",
                "Nawabshah, Pakistan",
                "Okara, Pakistan",
                "Peshawar, Pakistan",
                "Rawalpindi, Pakistan",
                "Rahim Yar Khan, Pakistan",
                "Sahiwal, Pakistan",
                "Sargodha, Pakistan",
                "Sialkot, Pakistan",
                "Sheikhupura, Pakistan",
                "Swat, Pakistan",
                "Sukkur, Pakistan",
                "Turbat, Pakistan",
                "Vehari, Pakistan",
                "Zhob, Pakistan"
        };

        JComboBox locationsComboBox = new JComboBox(pakistanLocations);
        locationsComboBox.setPreferredSize(new Dimension(400, 40));
        locationsComboBox.setMaximumRowCount(4);

        locationContainer.add(locationLabel);
        locationContainer.add(locationsComboBox);

        JPanel skillsContainer = new JPanel();
        skillsContainer.setPreferredSize(new Dimension(410, 80));
//        skillsContainer.setBackground(Color.pink);
        skillsContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        skillsContainer.setOpaque(false);

        JLabel skillsLabel = new JLabel("Enter Skills you have:");
        Utility.customizeLabel(skillsLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JTextField skillsField = new JTextField();
        Utility.customizeTextField(skillsField, 400, 40, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);
        maximumTextFieldEntries(skillsField, 15);

        skillsContainer.add(skillsLabel);
        skillsContainer.add(skillsField);

        JPanel selectedSkillsContainer = new JPanel();
        selectedSkillsContainer.setPreferredSize(new Dimension(410, 135));
//        selectedSkillsContainer.setBackground(Color.pink);
        selectedSkillsContainer.setOpaque(false);

        JLabel selectedSkillsLabel = new JLabel("Selected Skills:");
        Utility.customizeLabel(selectedSkillsLabel, new Font("Arial", Font.BOLD, 15), Color.black);
        selectedSkillsLabel.setPreferredSize(new Dimension(400, 20));
        selectedSkillsLabel.setHorizontalAlignment(JLabel.CENTER);

        selectedSkillsContainer.add(selectedSkillsLabel);

        final int[] totalSkillsAdded = {0};
        skillsField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (totalSkillsAdded[0] < 4) {
                    addSkills(skillsField.getText(), selectedSkillsContainer, totalSkillsAdded);
                    skillsField.setText("");
                    totalSkillsAdded[0]++;
                } else {
                    JOptionPane.showMessageDialog(null, "You have reached the skill limit!", "Warning", JOptionPane.WARNING_MESSAGE);
                }
                System.out.println(Skills);
            }
        });

        JPanel shortBioContainer = new JPanel();
        shortBioContainer.setPreferredSize(new Dimension(410, 120));
//        shortBioContainer.setBackground(Color.pink);
        shortBioContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        shortBioContainer.setOpaque(false);

        JLabel shortBioLabel = new JLabel("Add Short Bio:");
        Utility.customizeLabel(shortBioLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        JTextArea shortBioArea = new JTextArea();
        Utility.customizeTextArea(shortBioArea, 400, 180, new Color(0xe6e4e1), new Font("Arial", Font.PLAIN, 18), Color.black, Color.black);
        maximumTextAreaEntries(shortBioArea, 200);
        JScrollPane shortBioAreaScrollPane = new JScrollPane(shortBioArea);
        shortBioAreaScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        shortBioAreaScrollPane.setPreferredSize(new Dimension(400, 75));

        shortBioContainer.add(shortBioLabel);
        shortBioContainer.add(shortBioAreaScrollPane);

        JPanel preferredCommunicationMethodContainer = new JPanel();
        preferredCommunicationMethodContainer.setPreferredSize(new Dimension(410, 80));
//        preferredCommunicationMethodContainer.setBackground(Color.pink);
        preferredCommunicationMethodContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        preferredCommunicationMethodContainer.setOpaque(false);

        JLabel preferredCommunicationMethodLabel = new JLabel("Select Communication method:");
        Utility.customizeLabel(preferredCommunicationMethodLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        String[] communicationMethods = {
                "select",
                "Email",
                "Phone Call",
                "SMS",
                "Video Call",
                "Telegram",
                "WhatsApp",
                "Messenger",
                "Google Meet",
        };

        JComboBox preferredCommunicationMethodComboBox = new JComboBox(communicationMethods);
        preferredCommunicationMethodComboBox.setPreferredSize(new Dimension(400, 40));
        preferredCommunicationMethodComboBox.setMaximumRowCount(4);


        preferredCommunicationMethodContainer.add(preferredCommunicationMethodLabel);
        preferredCommunicationMethodContainer.add(preferredCommunicationMethodComboBox);

        JPanel languageContainer = new JPanel();
        languageContainer.setPreferredSize(new Dimension(410, 100));
//        languageContainer.setBackground(Color.pink);
        languageContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        languageContainer.setOpaque(false);

        JLabel languageLabel = new JLabel("Select Language:");
        Utility.customizeLabel(languageLabel, new Font("Arial", Font.BOLD, 15), Color.black);

        String[] languages = {
                "select",
                "Urdu",
                "English",
                "English, Urdu",
                "English, Spanish",
                "English, French",
                "English, Chinese",
                "English, Arabic",
                "Urdu, Punjabi",
                "English, Hindi",
                "English, German",
                "English, Japanese",
                "English, Russian",
                "Spanish, Portuguese",
                "French, Arabic",
                "Urdu, Pashto",
                "English, Italian",
                "Chinese, English, French",
                "Hindi, English, Punjabi",
                "Urdu, Sindhi, English",
                "English, Korean",
                "Arabic, English, French",
                "English, Turkish"
        };

        JComboBox languageComboBox = new JComboBox(languages);
        languageComboBox.setPreferredSize(new Dimension(400, 40));
        languageComboBox.setMaximumRowCount(4);

        languageContainer.add(languageLabel);
        languageContainer.add(languageComboBox);

        JButton registerBtn = new JButton("Register");
        registerBtn.setFocusable(false);
        registerBtn.setBackground(new Color(0x2d67e4));
        registerBtn.setForeground(Color.white);
        registerBtn.setBorder(null);
        registerBtn.setPreferredSize(new Dimension(400, 40));
        registerBtn.setFont(new Font("Arial", Font.BOLD, 15));
        registerBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (fullNameField.getText().isEmpty() || userNameField.getText().isEmpty() || emailField.getText().isEmpty() || passwordField.getText().isEmpty() || ageField.getText().isEmpty() || phoneNumberField.getText().isEmpty() || shortBioArea.getText().isEmpty() || locationsComboBox.getSelectedItem().equals("select") || preferredCommunicationMethodComboBox.getSelectedItem().equals("select") || languageComboBox.getSelectedItem().equals("select") || genderGroup.getSelection() == null || Skills.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Fill or select all the fields.", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    if (!(insertDataIntoJDBC(fullNameField.getText(), phoneNumberField.getText(), userNameField.getText(), emailField.getText(), passwordField.getText(), Integer.parseInt(ageField.getText()), genderGroup.getSelection().getActionCommand(), (String) locationsComboBox.getSelectedItem(), shortBioArea.getText(), (String) preferredCommunicationMethodComboBox.getSelectedItem(), (String) languageComboBox.getSelectedItem()))) {
                        resetFields(fullNameField, userNameField, emailField, passwordField, ageField, phoneNumberField, genderGroup, locationsComboBox, shortBioArea, preferredCommunicationMethodComboBox, languageComboBox, selectedSkillsContainer, totalSkillsAdded);
                    }
                }
            }
        });

        textFieldsContainer.add(fullNameContainer);
        textFieldsContainer.add(userNameContainer);
        textFieldsContainer.add(emailContainer);
        textFieldsContainer.add(passwordContainer);
        textFieldsContainer.add(ageContainer);
        textFieldsContainer.add(phoneNumberContainer);
        textFieldsContainer.add(genderContainer);
        textFieldsContainer.add(locationContainer);
        textFieldsContainer.add(skillsContainer);
        textFieldsContainer.add(selectedSkillsContainer);
        textFieldsContainer.add(shortBioContainer);
        textFieldsContainer.add(preferredCommunicationMethodContainer);
        textFieldsContainer.add(languageContainer);
        textFieldsContainer.add(registerBtn);


        JPanel loginBtnContainer = new JPanel();
        loginBtnContainer.setPreferredSize(new Dimension(400, 100));
//        loginBtnContainer.setBackground(Color.GREEN);
        loginBtnContainer.setOpaque(false);

        loginBtn = new JButton("Already have an account? Login");
        loginBtn.setBorder(null);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 15));
        loginBtn.setForeground(Color.white);
        loginBtn.setBackground(new Color(0x3c3f41));
        loginBtn.setPreferredSize(new Dimension(350, 35));
        loginBtn.setFocusable(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginBtnContainer.add(loginBtn);

        registerForm.add(title, BorderLayout.NORTH);
        registerForm.add(textFieldsContainer, BorderLayout.CENTER);
        registerForm.add(loginBtnContainer, BorderLayout.SOUTH);

        this.add(registerForm);
    }

    private void customizeLabel(JLabel label, Font font, Color bgColor, Color fgColor) {
        label.setFont(font);
        label.setForeground(fgColor);
        label.setBackground(bgColor);
        label.setOpaque(true);
        label.setBorder(new EmptyBorder(10, 20, 10, 20));
    }

    private void maximumTextFieldEntries(JTextField textField, int maximumEntries) {
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (textField.getText().length() >= maximumEntries) {
                    e.consume();
                }
            }
        });
    }

    private void maximumTextAreaEntries(JTextArea textArea, int maximumEntries) {
        textArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (textArea.getText().length() >= maximumEntries) {
                    e.consume();
                }
            }
        });
    }

    private void addSkills(String skill, JPanel container, final int[] totalSkillsAdded) {

        Skills.add(Utility.convertFirstCharOfEachWordToUpperCase(skill));
        JLabel skillLabel = new JLabel(Utility.convertFirstCharOfEachWordToUpperCase(skill));
        skillLabel.setToolTipText("click to remove skill");
        customizeLabel(skillLabel, new Font("Arial", Font.BOLD, 15), new Color(0x2d67e4), Color.white);
        container.add(skillLabel);
        container.revalidate();

        skillLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                container.remove(skillLabel);
                Skills.remove(skill);
                container.revalidate();
                container.repaint();
                totalSkillsAdded[0]--;
            }
        });
    }

    private void resetFields(JTextField fullName, JTextField userName, JTextField email, JTextField password, JTextField age, JTextField phoneNumber, ButtonGroup genderGroup, JComboBox location, JTextArea shortBio, JComboBox communicationMethod, JComboBox language, JPanel selectedSkillsContainer, int[] totalSkillsAdded) {
        fullName.setText("");
        userName.setText("");
        email.setText("");
        password.setText("");
        age.setText("");
        phoneNumber.setText("");
        genderGroup.clearSelection();
        location.setSelectedIndex(0);
        shortBio.setText("");
        communicationMethod.setSelectedIndex(0);
        language.setSelectedIndex(0);
        Skills.clear();
        totalSkillsAdded[0] = 0;
        selectedSkillsContainer.removeAll();
        selectedSkillsContainer.revalidate();
        selectedSkillsContainer.repaint();
    }

    boolean insertDataIntoJDBC(String fullName, String phoneNumber, String userName, String email, String password, int age, String gender, String location, String shortBio, String communicationMethod, String language) {
        JDBCUtil jdbcUtil = new JDBCUtil();
        String query = "INSERT INTO users (fullName, phoneNumber, userName, email, password, age, gender, location, shortBio, communicationMethod, language, skills) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        boolean isError = false;

        String skills = Skills.get(0);
        for (int i = 1; i < Skills.size(); i++) {
            skills = skills + "," + Skills.get(i);
        }

        try (Connection connection = jdbcUtil.getConnection()) {
            System.out.println("connection successful");

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, fullName);
            statement.setString(2, phoneNumber);
            statement.setString(3, userName);
            statement.setString(4, email);
            statement.setString(5, password);
            statement.setInt(6, age);
            statement.setString(7, gender);
            statement.setString(8, location);
            statement.setString(9, shortBio);
            statement.setString(10, communicationMethod);
            statement.setString(11, language);
            statement.setString(12, skills);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Register Successfully.");
                JOptionPane.showMessageDialog(null, "You have successfully registered. Thank you!", "Registration Successful", JOptionPane.INFORMATION_MESSAGE);
            } else {
                System.out.println("registration failed.");
            }
        } catch (Exception e) {

            String message = e.getMessage();

            if (message.contains("userName")) {
                JOptionPane.showMessageDialog(null, "The username is already taken. Please choose another one.", "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
                isError = true;
            } else if (message.contains("email")) {
                JOptionPane.showMessageDialog(null, "The email is already taken. Please choose another one.", "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
                isError = true;
            } else {
                System.err.println("Connection failed: " + e.getMessage());
                JOptionPane.showMessageDialog(null, "Connection failed. We apologize for the inconvenience.", "Connection Error", JOptionPane.ERROR_MESSAGE);
                isError = true;
            }
        }
        return isError;
    }
}
