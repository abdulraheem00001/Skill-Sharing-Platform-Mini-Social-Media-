import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class LoginWindow extends JFrame {

    LoginWindow() {
        this.setTitle("Welcome to Trade My Skill");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(900, 700);
        this.setResizable(false);

        ImageIcon logo = new ImageIcon("TradeMySkillLogo.png");
        this.setIconImage(logo.getImage());

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.X_AXIS));

        JPanel navBarPanel = new JPanel();
        navBarPanel.setBackground(new Color(0xe6e4e1));
        navBarPanel.setPreferredSize(new Dimension(300, 700));
        navBarPanel.setLayout(new FlowLayout(FlowLayout.CENTER,0,250));

        JPanel navBarBtnContainer = new JPanel();
        navBarBtnContainer.setBackground(new Color(0xe6e4e1));
        navBarBtnContainer.setPreferredSize(new Dimension(300, 150));
        navBarBtnContainer.setLayout(new FlowLayout(FlowLayout.CENTER,0,15));

        JButton loginBtnNavBar = new JButton("Log In");
        customizeButton(loginBtnNavBar,Color.blue,Color.white,"Click to login");
        loginBtnNavBar.setPreferredSize(new Dimension(200,40));
        loginBtnNavBar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton registerBtnNavBar = new JButton("Register");
        customizeButton(registerBtnNavBar,new Color(0xe6e4e1),Color.black,"Click to register");
        registerBtnNavBar.setPreferredSize(new Dimension(200,40));
        registerBtnNavBar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        navBarBtnContainer.add(loginBtnNavBar);
        navBarBtnContainer.add(registerBtnNavBar);

        navBarPanel.add(navBarBtnContainer);

        JPanel loginFormContainer = new JPanel();
        loginFormContainer.setBackground(Color.white);
        loginFormContainer.setPreferredSize(new Dimension(600, 700));
        loginFormContainer.setLayout(new GridBagLayout());

        JPanel loginForm = new JPanel();
//        loginForm.setBackground(Color.red);
        loginForm.setPreferredSize(new Dimension(450,470));
        loginForm.setLayout(new BorderLayout());
        loginForm.setOpaque(false);

        JLabel title = new JLabel("Log In");
        title.setForeground(Color.black);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setPreferredSize(new Dimension(400,60));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel TextFieldsContainer = new JPanel();
        TextFieldsContainer.setPreferredSize(new Dimension(350,400));
        TextFieldsContainer.setOpaque(false);
//        TextFieldsContainer.setBackground(Color.blue);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setForeground(Color.black);
        emailLabel.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField emailField = new JTextField();
        emailField.setForeground(Color.black);
        emailField.setPreferredSize(new Dimension(400,40));
        emailField.setFont(new Font("Arial", Font.PLAIN, 18));
        emailField.setBackground(new Color(0xe6e4e1));

        emailField.setHorizontalAlignment(JTextField.CENTER);

        JPanel emailContainer = new JPanel();
        emailContainer.setPreferredSize(new Dimension(410,80));
//        emailContainer.setBackground(Color.pink);
        emailContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        emailContainer.setOpaque(false);


        emailContainer.add(emailLabel);
        emailContainer.add(emailField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.black);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 15));

        JPasswordField passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(400,40));
        passwordField.setBackground(new Color(0xe6e4e1));
        passwordField.setForeground(Color.black);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField.setHorizontalAlignment(JTextField.CENTER);

        JPanel passwordContainer = new JPanel();
        passwordContainer.setPreferredSize(new Dimension(410,100));
//        passwordContainer.setBackground(Color.green);
        passwordContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
        passwordContainer.setOpaque(false);

        passwordContainer.add(passwordLabel);
        passwordContainer.add(passwordField);

        JButton loginBtn = new JButton("Log In");
        loginBtn.setFocusable(false);
        loginBtn.setBackground(new Color(0x2d67e4));
        loginBtn.setForeground(Color.white);
        loginBtn.setBorder(null);
        loginBtn.setPreferredSize(new Dimension(400,40));
        loginBtn.setFont(new Font("Arial", Font.BOLD, 15));
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(emailField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "Email field cannot be empty. Please enter your email address.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else if (passwordField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Password cannot be empty. Please enter your password.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else {
                    login(emailField.getText(),passwordField.getText());
                }
            }
        });

        TextFieldsContainer.add(emailContainer);
        TextFieldsContainer.add(passwordContainer);
        TextFieldsContainer.add(loginBtn);

        JPanel registerBtnPanel = new JPanel();
//        registerBtnPanel.setBackground(Color.GREEN);
        registerBtnPanel.setOpaque(false);
        registerBtnPanel.setPreferredSize(new Dimension(600,60));

        JButton registerBtn = new JButton("Do not have an account? Register");
        registerBtn.setFocusable(false);
        registerBtn.setBackground(new Color(0x3c3f41));
        registerBtn.setForeground(Color.white);
        registerBtn.setFont(new Font("Arial", Font.BOLD, 15));
        registerBtn.setBorder(null);
        registerBtn.setPreferredSize(new Dimension(350,35));
        registerBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        registerBtnPanel.add(registerBtn);

        loginForm.add(title,BorderLayout.NORTH);
        loginForm.add(TextFieldsContainer,BorderLayout.CENTER);
        loginForm.add(registerBtnPanel,BorderLayout.SOUTH);

        loginFormContainer.add(loginForm);

        RegisterWindow registerWindow = new RegisterWindow();
        JScrollPane scrollPane = new JScrollPane(registerWindow);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVisible(false);

        container.add(navBarPanel);
        container.add(loginFormContainer);
        container.add(scrollPane);

        registerWindow.loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginBtnNavBar.setBackground(Color.blue);
                loginBtnNavBar.setForeground(Color.white);
                registerBtnNavBar.setBackground(new Color(0xe6e4e1));
                registerBtnNavBar.setForeground(Color.black);
                loginFormContainer.setVisible(true);
                scrollPane.setVisible(false);
            }
        });

        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerBtnNavBar.setBackground(Color.blue);
                registerBtnNavBar.setForeground(Color.white);
                loginBtnNavBar.setBackground(new Color(0xe6e4e1));
                loginBtnNavBar.setForeground(Color.black);
                loginFormContainer.setVisible(false);
                scrollPane.setVisible(true);
            }
        });

        loginBtnNavBar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginBtnNavBar.setBackground(Color.blue);
                registerBtnNavBar.setBackground(new Color(0xe6e4e1));
                loginBtnNavBar.setForeground(Color.white);
                registerBtnNavBar.setForeground(Color.black);
                loginFormContainer.setVisible(true);
                scrollPane.setVisible(false);

            }
        });
        registerBtnNavBar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerBtnNavBar.setBackground(Color.blue);
                loginBtnNavBar.setBackground(new Color(0xe6e4e1));
                registerBtnNavBar.setForeground(Color.white);
                loginBtnNavBar.setForeground(Color.black);
                loginFormContainer.setVisible(false);
                scrollPane.setVisible(true);
            }
        });


        this.add(container, BorderLayout.CENTER);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void customizeButton(JButton button, Color bgColor, Color fgColor, String toolTipText){
        button.setFocusable(false);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setBorder(null);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setToolTipText(toolTipText);
    }

    private void login(String email,String password){

        JDBCUtil jdbcUtil = new JDBCUtil();
        String query = "SELECT fullName, phoneNumber, userName, email, password, age, gender, location, shortBio, communicationMethod, language, skills FROM users WHERE email = ?";

        try {
            Connection connection = jdbcUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,email);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()){
                if(resultSet.getString("password").equals(password)){
                    LoginUserDetails.setUserDetails(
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
                    TradeMySkillHomeWindow tradeMySkillHomeWindow = new TradeMySkillHomeWindow();
                    this.dispose();
                }
                else{
                    JOptionPane.showMessageDialog(null, "The password you entered is incorrect. Please check and try again.", "Invalid Password", JOptionPane.ERROR_MESSAGE);

                }
            }
            else {
                JOptionPane.showMessageDialog(null,"The email address you entered is invalid. Please try again.","Invalid Email",JOptionPane.ERROR_MESSAGE);
            }

        }catch (Exception e){
            System.out.println(e);
            System.out.println("hi");
        }
    }
}
