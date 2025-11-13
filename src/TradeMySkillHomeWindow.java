import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;

public class TradeMySkillHomeWindow extends JFrame {

    static JPanel home;
    static JPanel postsContainer;

    TradeMySkillHomeWindow() {
        JFrame tradeMySkillWindow = new JFrame("Trade My Skill");
        tradeMySkillWindow.setExtendedState(JFrame.MAXIMIZED_BOTH);
        tradeMySkillWindow.setResizable(false);
        tradeMySkillWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tradeMySkillWindow.setLayout(new BorderLayout());

        ImageIcon logo = new ImageIcon("TradeMySkillLogo.png");
        tradeMySkillWindow.setIconImage(logo.getImage());

        JPanel navBar = new JPanel();
        navBar.setPreferredSize(new Dimension(0, 100));
        navBar.setBackground(Color.white);
        navBar.setLayout(new BoxLayout(navBar, BoxLayout.X_AXIS));

        JPanel logoContainer = new JPanel();
        logoContainer.setPreferredSize(new Dimension(20, 0));
        logoContainer.setLayout(new BorderLayout());
        logoContainer.setOpaque(false);

        ImageIcon logoIcon = new ImageIcon("TradeMySkillLogo.png");
        Image scaledLogo = logoIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);

        ImageIcon resizeLogoIcon = new ImageIcon(scaledLogo);

        JLabel logoLabel = new JLabel();
        logoLabel.setIcon(resizeLogoIcon);
        logoLabel.setHorizontalAlignment(JLabel.CENTER);
        logoLabel.setVerticalAlignment(JLabel.CENTER);

        logoContainer.add(logoLabel);

        JPanel navBarLeftSide = new JPanel();
        navBarLeftSide.setBackground(Color.pink);
        navBarLeftSide.setPreferredSize(new Dimension(500, 0));
        navBarLeftSide.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 25));
        navBarLeftSide.setOpaque(false);

        ImageIcon searchIcon = new ImageIcon("search-icon.png");

        JLabel searchIconLabel = new JLabel();
        searchIconLabel.setBackground(new Color(0xe6e4e1));
        searchIconLabel.setOpaque(true);
        searchIconLabel.setIcon(searchIcon);
        searchIconLabel.setPreferredSize(new Dimension(50, 50));
        searchIconLabel.setHorizontalAlignment(JLabel.CENTER);

        JTextField searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(200, 50));
        searchField.setBackground(new Color(0xe6e4e1));
        searchField.setBorder(null);
        searchField.setFont(new Font("Open Sans", Font.PLAIN, 18));

        navBarLeftSide.add(searchIconLabel);
        navBarLeftSide.add(searchField);

        JPanel navBarRightSide = new JPanel();
        navBarRightSide.setBackground(Color.green);
        navBarRightSide.setPreferredSize(new Dimension(700, 0));
        navBarRightSide.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 5));
        navBarRightSide.setOpaque(false);

        ImageIcon homeIcon = new ImageIcon("home-icon.png");
        ImageIcon profileIcon = new ImageIcon("profile-icon.png");
        ImageIcon addIcon = new ImageIcon("add-icon.png");

        JButton homeBtn = new JButton("Home");
        Utility.customizeBtn(homeBtn, 90, 80, Color.white, Color.BLACK, new Font("Open Sans", Font.BOLD, 15), new Color(0xe6e4e1), Color.white);
        homeBtn.setIcon(homeIcon);
        homeBtn.setHorizontalTextPosition(JButton.CENTER);
        homeBtn.setVerticalTextPosition(JButton.BOTTOM);
        homeBtn.setIconTextGap(-1);

        JButton profileBtn = new JButton("Profile");
        Utility.customizeBtn(profileBtn, 90, 80, Color.white, Color.BLACK, new Font("Open Sans", Font.BOLD, 15), new Color(0xe6e4e1), Color.white);
        profileBtn.setIcon(profileIcon);
        profileBtn.setHorizontalTextPosition(JButton.CENTER);
        profileBtn.setVerticalTextPosition(JButton.BOTTOM);
        profileBtn.setIconTextGap(-1);

        JButton addPostBtn = new JButton("Posts");
        Utility.customizeBtn(addPostBtn, 90, 80, Color.white, Color.BLACK, new Font("Open Sans", Font.BOLD, 15), new Color(0xe6e4e1), Color.white);
        addPostBtn.setIcon(addIcon);
        addPostBtn.setHorizontalTextPosition(JButton.CENTER);
        addPostBtn.setVerticalTextPosition(JButton.BOTTOM);
        addPostBtn.setIconTextGap(-1);

        navBarRightSide.add(homeBtn);
        navBarRightSide.add(addPostBtn);
        navBarRightSide.add(profileBtn);

        navBar.add(logoContainer);
        navBar.add(navBarLeftSide);
        navBar.add(navBarRightSide);

        JPanel mainContainer = new JPanel();
        mainContainer.setBackground(new Color(0xe6e4e1));
        mainContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 20));

        JScrollPane mainContainerScrollPane = new JScrollPane(mainContainer);
        mainContainerScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        home = new JPanel();
//        home.setPreferredSize(new Dimension(1300, 1500));
        home.setLayout(new BorderLayout());

        home.setBackground(Color.white);

        JLabel title = new JLabel("Home");
        title.setOpaque(true);
//        title.setBackground(new Color(0xe6e4e1));
        title.setBackground(Color.white);
        title.setForeground(new Color(0x2d67e4));
        title.setFont(new Font("Open Sans", Font.PLAIN, 18));
        title.setBorder(new EmptyBorder(10, 30, 10, 10));
        title.setPreferredSize(new Dimension(0, 50));

        postsContainer = new JPanel();
        postsContainer.setBackground(Color.white);
        postsContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        refreshHome();

        home.add(title, BorderLayout.NORTH);
        home.add(postsContainer, BorderLayout.CENTER);

        mainContainer.add(home);

        tradeMySkillWindow.add(navBar, BorderLayout.NORTH);
        tradeMySkillWindow.add(mainContainerScrollPane, BorderLayout.CENTER);

        tradeMySkillWindow.setVisible(true);

        ProfileWindow profileWindow = new ProfileWindow();
        profileWindow.setVisible(false);

        mainContainer.add(profileWindow);

        homeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                homeBtn.setEnabled(false);
                addPostBtn.setEnabled(true);
                profileBtn.setEnabled(true);

                home.setVisible(true);
                profileWindow.setVisible(false);

                postsContainer.removeAll();
                refreshHome();

            }
        });

        addPostBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddPostWindow();
            }
        });

        profileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profileBtn.setEnabled(false);
                homeBtn.setEnabled(true);
                addPostBtn.setEnabled(true);

                profileWindow.setVisible(true);
                home.setVisible(false);

            }
        });
        searchField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!refreshHomeOnSearch(Utility.convertFirstCharOfEachWordToUpperCase(searchField.getText()))) {
                    JOptionPane.showMessageDialog(null, "No results were found. Please check your input and try again.", "No Results", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    static void refreshHome() {
        JDBCUtil jdbcUtil = new JDBCUtil();
        String query = "Select * from Posts";
        int countPosts = 0;
        try {
            Connection connection = jdbcUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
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

            if (countPosts == 2) {
                home.setPreferredSize(new Dimension(1300, (countPosts * 300)));
                postsContainer.setPreferredSize(new Dimension(1300, countPosts * 300));
            } else {
                home.setPreferredSize(new Dimension(1300, (countPosts * 250)));
                postsContainer.setPreferredSize(new Dimension(1300, countPosts * 250));
            }

            home.revalidate();
            postsContainer.revalidate();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static boolean refreshHomeOnSearch(String search) {
        JDBCUtil jdbcUtil = new JDBCUtil();
        String query = "SELECT * FROM Posts";
        int countPosts = 0;
        boolean isPostSearch = false;
        boolean isPostFound = false;
        postsContainer.removeAll();
        try {
            Connection connection = jdbcUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String username = resultSet.getString("Username");
                String description = resultSet.getString("Description");
                String skillsToShare = resultSet.getString("SkillsToShare");
                String skillsToLearn = resultSet.getString("SkillsToLearn");
                String location = resultSet.getString("Location");
                String createdAt = resultSet.getString("CreatedAt");

                ArrayList<String> skills = new ArrayList<>(Arrays.asList(skillsToShare.split(",")));

                for (int i = 0; i < skills.size(); i++) {
                    if (skills.get(i).equals(search)) {
                        isPostSearch = true;
                    }
                }

                if (isPostSearch) {
                    isPostFound = true;
                    createPost CreatePost = new createPost(username, description, location, createdAt, skills, skillsToLearn);
                    postsContainer.add(CreatePost);
                    isPostSearch = false;
                    countPosts++;
                }

                postsContainer.revalidate();
                postsContainer.repaint();
            }

            if (countPosts <= 2) {
                home.setPreferredSize(new Dimension(1300, 600));
                postsContainer.setPreferredSize(new Dimension(1300, 600));
            } else {
                home.setPreferredSize(new Dimension(1300, (countPosts * 250)));
                postsContainer.setPreferredSize(new Dimension(1300, countPosts * 250));
            }

            home.revalidate();
            postsContainer.revalidate();

        } catch (Exception e) {
            System.out.println(e);
        }
        return isPostFound;
    }

}
