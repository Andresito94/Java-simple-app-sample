import javax.swing.*;
import java.awt.*;

public class Main { // I use Main instead of App.

    private static JFrame createForm() {
        JFrame frame = new JFrame("My Login Form!");
        frame.setLayout(new GridBagLayout());

        JLabel usernameLabel = new JLabel("Username: ");
        JComboBox<String> usernameField = new JComboBox<>();
        usernameField.addItem("-- SELECT --");
        usernameField.addItem("Admin");
        usernameField.addItem("User");
        usernameField.addItem("Auditor");

        JLabel passwordLabel = new JLabel("Password: ");
        JPasswordField passwordField = new JPasswordField(15);
        JButton loginButton = new JButton("Login");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        frame.add(usernameLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        frame.add(usernameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        frame.add(passwordLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        frame.add(passwordField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        frame.add(loginButton, gbc);

        usernameField.addActionListener(event -> {
            @SuppressWarnings("unchecked")
            JComboBox<String> source = (JComboBox<String>) event.getSource();
            String selectedUser = (String) source.getSelectedItem();
            if ("Auditor".equals(selectedUser)) {
                passwordLabel.setText("Auditor ID:");
            } else {
                passwordLabel.setText("Password: ");
            }
        });

        loginButton.addActionListener(event -> {
            String selectedUser = (String) usernameField.getSelectedItem();
            String password = new String(passwordField.getPassword());
            if ("-- SELECT --".equals(selectedUser)) {
                System.out.println("Invalid username");
                return;
            }
            if (password.isEmpty()) {
                System.out.println("Invalid password");
                return;
            }
            System.out.println(selectedUser + " logged in with " + password);
        });

        return frame;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = createForm();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();                      // <-- sizes components properly
            frame.setLocationRelativeTo(null); // <-- centers the window
            frame.setVisible(true);
        });
    }
}

/* 
// LoginView.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

// LoginModel.java

public class LoginModel {
    private final String[] usernames = {"-- SELECT --", "Admin", "User", "Auditor"};

    public String[] getUsernames() {
        return usernames;
    }
}

public class LoginView {
    private JFrame frame;
    private JComboBox<String> usernameField;
    private JPasswordField passwordField;
    private JLabel passwordLabel;
    private JButton loginButton;

    public LoginView(LoginModel model) {
        frame = new JFrame("My Login Form!");
        frame.setLayout(new GridBagLayout());
        frame.setSize(300, 300);

        JLabel usernameLabel = new JLabel("Username: ");
        usernameField = new JComboBox<>(model.getUsernames());
        passwordLabel = new JLabel("Password: ");
        passwordField = new JPasswordField(15);
        loginButton = new JButton("Login");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(usernameLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        frame.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        frame.add(passwordLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        frame.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        frame.add(loginButton, gbc);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public String getUsername() {
        return usernameField.getSelectedItem().toString();
    }

    public String getPassword() {
        return new String(passwordField.getPassword()).trim();
    }

    public void setPasswordLabel(String value) {
        passwordLabel.setText(value);
    }

    public void registerListener(ActionListener listener) {
        loginButton.addActionListener(listener);
        usernameField.addActionListener(listener);
    }
}

// LoginController.java
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController implements ActionListener {
    private LoginView view;

    public LoginController() {
        this.view = new LoginView(new LoginModel());
        view.registerListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            handleLoginButton();
        } else if (e.getSource() instanceof JComboBox) {
            handleUsernameField(view.getUsername());
        }
    }

    private void handleLoginButton() {
        if (view.getUsername().equals("-- SELECT --")) {
            System.out.println("Invalid username!");
            return;
        }

        if (view.getPassword().isEmpty()) {
            System.out.println("Invalid password!");
            return;
        }

        System.out.println(view.getUsername() + " logged in with " + view.getPassword());
    }

    private void handleUsernameField(String username) {
        if (username.equals("Auditor")) {
            view.setPasswordLabel("Auditor ID:");
        } else {
            view.setPasswordLabel("Password:");
        }
    }
}

// Main.java (was App.java)
public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new LoginController());
    }
}
*/