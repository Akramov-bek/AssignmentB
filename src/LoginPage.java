import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends JFrame {

    // Example usernames and passwords
    String[] usernames = {"admin", "user1", "test", "akramoak"};
    String[] passwords = {"1234", "pass1", "abc", "7777"};

    public LoginPage() {
        setTitle("Login Page");
        setSize(450, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(30, 144, 255));

        JLabel titleLabel = new JLabel("Welcome Back", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(new EmptyBorder(20, 10, 10, 10));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(7, 1, 10, 10));
        formPanel.setBorder(new EmptyBorder(20, 40, 20, 40));
        formPanel.setBackground(Color.WHITE);

        JLabel userLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JButton loginButton = new JButton("Log In");
        loginButton.setBackground(new Color(30, 144, 255));
        loginButton.setForeground(Color.WHITE);

        // Result label (empty at start)
        JLabel resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setForeground(Color.RED);

        // 🔥 Action Listener
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String enteredUser = usernameField.getText();
                String enteredPass = new String(passwordField.getPassword());

                boolean match = false;

                // Check all username/password pairs
                for (int i = 0; i < usernames.length; i++) {
                    if (enteredUser.equals(usernames[i]) &&
                            enteredPass.equals(passwords[i])) {
                        match = true;
                        break;
                    }
                }

                // Update label based on result
                if (match) {
                    resultLabel.setForeground(new Color(0, 150, 0));
                    resultLabel.setText("Successfully logged in");
                } else {
                    resultLabel.setForeground(Color.RED);
                    resultLabel.setText("Incorrect username/password");
                }
            }
        });

        formPanel.add(userLabel);
        formPanel.add(usernameField);
        formPanel.add(passLabel);
        formPanel.add(passwordField);
        formPanel.add(loginButton);
        formPanel.add(resultLabel);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(new Color(30, 144, 255));
        centerWrapper.add(formPanel);

        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}