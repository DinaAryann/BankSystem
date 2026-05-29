/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
/**
 *
 * @author dinaa
 */
public class UserForm extends javax.swing.JFrame {
private logic.User currentUser;
public void setUserDetails(String fullName, String nationalId, String email, String phone, String city) {
        // Assume you have labels in your UserForm like lblFullName, lblNationalId, etc.
        lblProfileFullName.setText(fullName);
        lblNationalId.setText(nationalId);
        lblProfileEmail.setText(email);
        lblProfilePhone.setText(phone);
        label.setText(city);
    }

    /**
     * Creates new form UserForm
     */
    public UserForm(logic.User user) {
        
        initComponents();
        this.currentUser = user;
     if (this.currentUser != null) {
            // 1. Populate Personal Profile Data
            lblUserFormHeader.setText("WELCOME, " + this.currentUser.getFullName().toUpperCase() + "!");
            lblProfileFullName.setText(this.currentUser.getFullName());
            lblProfileUsername.setText(this.currentUser.getUsername());
            lblProfileEmail.setText(this.currentUser.getEmail());
            lblProfilePhone.setText(this.currentUser.getPhone());
            logic.DashboardLogic loader = new logic.DashboardLogic();
            double[] balances = loader.getUserBalances(this.currentUser.getUserId());
            lblProfileCheckingBalance.setText("$" + String.format("%.2f", balances[0]));
            lblProfileSavingsBalance.setText("$" + String.format("%.2f", balances[1]));
            loadRecentTransactions();
     }
     initNavigationListeners();
    }
    
    public UserForm() {
        initComponents();
    }
    
    private void changePassword(String oldPassword, String newPassword) {
    String sql = "UPDATE logins SET password_hash = ? WHERE user_id = ? AND password_hash = ?";
    try (java.sql.Connection conn = logic.DatabaseConnection.getConnection();
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, newPassword);
        pstmt.setInt(2, this.currentUser.getUserId());
        pstmt.setString(3, oldPassword);
        int rows = pstmt.executeUpdate();
        if (rows > 0) {
            javax.swing.JOptionPane.showMessageDialog(null, "Password changed successfully!");
        } else {
            javax.swing.JOptionPane.showMessageDialog(null, "Current password is incorrect.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    } catch (java.sql.SQLException e) {
        e.printStackTrace();
    }
}
    
    
    
private void loadRecentTransactions() {
      if (this.currentUser == null) return;

    logic.DashboardLogic loader = new logic.DashboardLogic();
    // This matches the ArrayList<Object[]> return type in your DashboardLogic
    java.util.ArrayList<Object[]> transactions = loader.getRecentTransactions(this.currentUser.getUserId());

    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblProfileRecentTransactions.getModel();
    model.setRowCount(0); // Clears the table

    for (Object[] row : transactions) {
        // Adding the array directly to the model
        model.addRow(row);
    }
    }

    private void initNavigationListeners() {
        btnProfileLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                new LoginForm().setVisible(true);
                dispose();
            }
        });
         btnLinkSupport.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            String query = javax.swing.JOptionPane.showInputDialog(null, "How can we help you today?", "Contact Support", javax.swing.JOptionPane.QUESTION_MESSAGE);
            if (query != null && !query.trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(null, "Your message has been sent!\nA support agent will contact you shortly.", "Support", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }
        }
    });

    // Set Travel Notices
    btnLinkTravel.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            String destination = javax.swing.JOptionPane.showInputDialog(null, "Enter your travel destination:", "Set Travel Notice", javax.swing.JOptionPane.QUESTION_MESSAGE);
            if (destination != null && !destination.trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(null, "Travel notice set for: " + destination + "\nYour card will work internationally.", "Travel Notice", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }
        }
    });
     btnLinkCardControl.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            String[] options = {"Freeze Card", "Unfreeze Card", "Report Lost/Stolen", "Cancel"};
            int choice = javax.swing.JOptionPane.showOptionDialog(null, "What would you like to do with your card?", "Debit Card Control",
                javax.swing.JOptionPane.DEFAULT_OPTION, javax.swing.JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
            if (choice == 0) javax.swing.JOptionPane.showMessageDialog(null, "Your card has been frozen.");
            else if (choice == 1) javax.swing.JOptionPane.showMessageDialog(null, "Your card has been unfrozen.");
            else if (choice == 2) javax.swing.JOptionPane.showMessageDialog(null, "A replacement card will be mailed to you within 5-7 business days.");
        }
    });

    // Text Documents
    btnDocText.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            javax.swing.JOptionPane.showMessageDialog(null, "No text documents available at this time.", "Text Documents", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    });
    btnDocLoan.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            javax.swing.JTextField amountField = new javax.swing.JTextField();
            Object[] fields = {"Desired Loan Amount ($):", amountField};
            int result = javax.swing.JOptionPane.showConfirmDialog(null, fields, "Loan Application", javax.swing.JOptionPane.OK_CANCEL_OPTION);
            if (result == javax.swing.JOptionPane.OK_OPTION && !amountField.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(null, "Loan application for $" + amountField.getText() + " submitted!\nWe will review it within 3-5 business days.");
            }
        }
    });

    // Credit Report
    btnDocCredit.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            javax.swing.JOptionPane.showMessageDialog(null, "Credit Score: 720 (Good)\nStatus: No outstanding issues.", "Credit Report", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    });

    // Change Password checkbox
    chkChangePasswordOpt.addActionListener(new java.awt.event.ActionListener() {
    public void actionPerformed(java.awt.event.ActionEvent evt) {
        if (chkChangePasswordOpt.isSelected()) {
            javax.swing.JPasswordField oldPass = new javax.swing.JPasswordField();
            javax.swing.JPasswordField newPass = new javax.swing.JPasswordField();
            Object[] fields = {"Current Password:", oldPass, "New Password:", newPass};
            int result = javax.swing.JOptionPane.showConfirmDialog(null, fields, "Change Password", javax.swing.JOptionPane.OK_CANCEL_OPTION);
            if (result == javax.swing.JOptionPane.OK_OPTION) {
                String oldP = new String(oldPass.getPassword());
                String newP = new String(newPass.getPassword());
                if (!newP.isEmpty()) {
                    changePassword(oldP, newP);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(null, "New password cannot be empty.");
                }
            }
            chkChangePasswordOpt.setSelected(false);
        }
    }
});
    chkViewLoginHistoryOpt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            if (chkViewLoginHistoryOpt.isSelected()) {
                javax.swing.JOptionPane.showMessageDialog(null, "Last Login: Today\nPrevious Login: Yesterday\nLocation: Sulaymaniyah, IQ", "Login History", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                chkViewLoginHistoryOpt.setSelected(false);
            }
        }
    });
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblUserFormHeader = new javax.swing.JLabel();
        btnProfileLogout = new javax.swing.JButton();
        btnProfileLogout1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        label = new javax.swing.JLabel();
        lblProfileFullName = new javax.swing.JLabel();
        lblCity = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        lblNationalId = new javax.swing.JLabel();
        lblProfileEmail = new javax.swing.JLabel();
        lblProfileUsername = new javax.swing.JLabel();
        lblProfilePhone = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        lblProfileCheckingDetails = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        lblProfileCheckingBalance = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        lblProfileSavingsDetails = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        lblProfileSavingsBalance = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        chkViewLoginHistoryOpt = new javax.swing.JCheckBox();
        chkChangePasswordOpt = new javax.swing.JCheckBox();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        btnDocCredit = new javax.swing.JButton();
        btnDocText = new javax.swing.JButton();
        btnDocLoan = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProfileRecentTransactions = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        btnLinkCardControl = new javax.swing.JButton();
        btnLinkTransfer = new javax.swing.JButton();
        btnLinkSupport = new javax.swing.JButton();
        btnLinkTravel = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(231, 241, 246));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(26, 73, 112));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/cherry-taking-money-from-the-bank (3).png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 70, 60));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Banking System");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 24, 184, -1));

        lblUserFormHeader.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblUserFormHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblUserFormHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblUserFormHeader.setText("WELCOME, USER!");
        jPanel2.add(lblUserFormHeader, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, 200, 50));

        btnProfileLogout.setBackground(new java.awt.Color(26, 73, 112));
        btnProfileLogout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnProfileLogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons8-back-30.png"))); // NOI18N
        btnProfileLogout.setText("Back");
        btnProfileLogout.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 0));
        btnProfileLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfileLogoutActionPerformed(evt);
            }
        });
        jPanel2.add(btnProfileLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 10, 180, 50));

        btnProfileLogout1.setBackground(new java.awt.Color(26, 73, 112));
        btnProfileLogout1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnProfileLogout1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons8-logout-20.png"))); // NOI18N
        btnProfileLogout1.setText("LOGOUT");
        btnProfileLogout1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 0));
        btnProfileLogout1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfileLogout1ActionPerformed(evt);
            }
        });
        jPanel2.add(btnProfileLogout1, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 10, 180, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1040, 70));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons8-customer-100.png"))); // NOI18N
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 110, 110));

        label.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        label.setForeground(new java.awt.Color(20, 25, 30));
        label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label.setText("City");
        jPanel3.add(label, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 360, 140, 40));

        lblProfileFullName.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblProfileFullName.setForeground(new java.awt.Color(20, 25, 30));
        lblProfileFullName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProfileFullName.setText("USERNAME");
        jPanel3.add(lblProfileFullName, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 120, 40));

        lblCity.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCity.setForeground(new java.awt.Color(20, 25, 30));
        lblCity.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblCity.setText("sulaymaniah");
        jPanel3.add(lblCity, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 380, 120, 50));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(20, 25, 30));
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("Username");
        jPanel3.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 260, 130, 40));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(20, 25, 30));
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("Phone");
        jPanel3.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 310, 130, 40));

        lblNationalId.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNationalId.setForeground(new java.awt.Color(20, 25, 30));
        lblNationalId.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNationalId.setText("ID:");
        jPanel3.add(lblNationalId, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, 120, 40));

        lblProfileEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblProfileEmail.setForeground(new java.awt.Color(20, 25, 30));
        lblProfileEmail.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblProfileEmail.setText("Test@gmail.com");
        jPanel3.add(lblProfileEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 120, 50));

        lblProfileUsername.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblProfileUsername.setForeground(new java.awt.Color(20, 25, 30));
        lblProfileUsername.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblProfileUsername.setText("testusername");
        jPanel3.add(lblProfileUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 120, 50));

        lblProfilePhone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblProfilePhone.setForeground(new java.awt.Color(20, 25, 30));
        lblProfilePhone.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblProfilePhone.setText("038837733");
        jPanel3.add(lblProfilePhone, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 120, 50));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(20, 25, 30));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setText("Email");
        jPanel3.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 210, 120, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 260, 470));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(231, 241, 246));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblProfileCheckingDetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblProfileCheckingDetails.setForeground(new java.awt.Color(20, 25, 30));
        lblProfileCheckingDetails.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblProfileCheckingDetails.setText("Details");
        jPanel9.add(lblProfileCheckingDetails, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 100, 30));

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(20, 25, 30));
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel37.setText("Statements & Quick Transfer");
        jPanel9.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 200, 30));

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(20, 25, 30));
        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel38.setText("Details");
        jPanel9.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 100, 30));

        jLabel40.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(20, 25, 30));
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel40.setText("Checkings");
        jPanel9.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 100, 30));

        lblProfileCheckingBalance.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblProfileCheckingBalance.setForeground(new java.awt.Color(20, 25, 30));
        lblProfileCheckingBalance.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblProfileCheckingBalance.setText("$1,250.0");
        jPanel9.add(lblProfileCheckingBalance, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 100, 30));

        jPanel4.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 320, 60));

        jPanel10.setBackground(new java.awt.Color(231, 241, 246));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblProfileSavingsDetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblProfileSavingsDetails.setForeground(new java.awt.Color(20, 25, 30));
        lblProfileSavingsDetails.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblProfileSavingsDetails.setText("Details");
        jPanel10.add(lblProfileSavingsDetails, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 100, 30));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(20, 25, 30));
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel22.setText("Statements & Quick Transfer");
        jPanel10.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 200, 30));

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(20, 25, 30));
        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel35.setText("Savings");
        jPanel10.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 100, 30));

        lblProfileSavingsBalance.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblProfileSavingsBalance.setForeground(new java.awt.Color(20, 25, 30));
        lblProfileSavingsBalance.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblProfileSavingsBalance.setText("$1,250.0");
        jPanel10.add(lblProfileSavingsBalance, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 100, 30));

        jPanel4.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 320, 60));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(20, 25, 30));
        jLabel12.setText("ACCOUNTS & BALANCES");
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 290, 40));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, 350, 200));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(20, 25, 30));
        jLabel14.setText("Security");
        jPanel5.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 170, 40));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(20, 25, 30));
        jLabel16.setText("View Login History");
        jPanel5.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 130, 40));
        jPanel5.add(chkViewLoginHistoryOpt, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 130, 30, 20));
        jPanel5.add(chkChangePasswordOpt, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 30, 20));

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(20, 25, 30));
        jLabel32.setText("Change Password");
        jPanel5.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 130, 40));

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(20, 25, 30));
        jLabel33.setText("Change Password");
        jPanel5.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 130, 40));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 340, 170, 250));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(20, 25, 30));
        jLabel20.setText("Documents");
        jPanel6.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 170, 40));

        btnDocCredit.setBackground(new java.awt.Color(231, 241, 246));
        btnDocCredit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDocCredit.setForeground(new java.awt.Color(51, 51, 51));
        btnDocCredit.setText("Credit Report");
        jPanel6.add(btnDocCredit, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 140, 40));

        btnDocText.setBackground(new java.awt.Color(231, 241, 246));
        btnDocText.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDocText.setForeground(new java.awt.Color(51, 51, 51));
        btnDocText.setText("Text Documents");
        jPanel6.add(btnDocText, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 140, 40));

        btnDocLoan.setBackground(new java.awt.Color(231, 241, 246));
        btnDocLoan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDocLoan.setForeground(new java.awt.Color(51, 51, 51));
        btnDocLoan.setText("Loan Applications");
        btnDocLoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDocLoanActionPerformed(evt);
            }
        });
        jPanel6.add(btnDocLoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 140, 40));

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 340, 160, 250));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(20, 25, 30));
        jLabel10.setText("RECENT TRANSACTIONS");
        jPanel7.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 290, 40));

        tblProfileRecentTransactions.setBackground(new java.awt.Color(255, 255, 255));
        tblProfileRecentTransactions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Type", "Amount", "Date"
            }
        ));
        jScrollPane1.setViewportView(tblProfileRecentTransactions);

        jPanel7.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 290, 150));

        jPanel1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 120, 310, 200));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(20, 25, 30));
        jLabel13.setText("Debit Card Control");
        jPanel8.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 210, 130, 40));

        btnLinkCardControl.setBackground(new java.awt.Color(255, 255, 255));
        btnLinkCardControl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons8-magnetic-card-30.png"))); // NOI18N
        jPanel8.add(btnLinkCardControl, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 160, 110, 60));

        btnLinkTransfer.setBackground(new java.awt.Color(255, 255, 255));
        btnLinkTransfer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons8-transfer-40.png"))); // NOI18N
        btnLinkTransfer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLinkTransferActionPerformed(evt);
            }
        });
        jPanel8.add(btnLinkTransfer, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, 110, 60));

        btnLinkSupport.setBackground(new java.awt.Color(255, 255, 255));
        btnLinkSupport.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons8-online-support-35.png"))); // NOI18N
        btnLinkSupport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLinkSupportActionPerformed(evt);
            }
        });
        jPanel8.add(btnLinkSupport, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 50, 110, 60));

        btnLinkTravel.setBackground(new java.awt.Color(255, 255, 255));
        btnLinkTravel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons8-airplane-35.png"))); // NOI18N
        jPanel8.add(btnLinkTravel, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 110, 60));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(20, 25, 30));
        jLabel17.setText("Contact Support");
        jPanel8.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 100, 110, 40));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(20, 25, 30));
        jLabel18.setText("Set Travel Notices");
        jPanel8.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 130, 40));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(20, 25, 30));
        jLabel19.setText("LINKS & HELP");
        jPanel8.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 290, 40));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(20, 25, 30));
        jLabel21.setText("Make a Transfer");
        jPanel8.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 110, 40));

        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 340, 310, 250));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(20, 25, 30));
        jLabel23.setText("USER PROFILE");
        jPanel1.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 290, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 620));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDocLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDocLoanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDocLoanActionPerformed

    private void btnLinkTransferActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLinkTransferActionPerformed
        // TODO add your handling code here:
        new TransactionForm(this.currentUser).setVisible(true);
this.dispose(); // This closes the dashboard. Remove this if you want to keep the dashboard open.
    }//GEN-LAST:event_btnLinkTransferActionPerformed

    private void btnLinkSupportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLinkSupportActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_btnLinkSupportActionPerformed

    private void btnProfileLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileLogoutActionPerformed
        // TODO add your handling code here:
        new Dashboard(this.currentUser).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnProfileLogoutActionPerformed

    private void btnProfileLogout1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileLogout1ActionPerformed
        // TODO add your handling code here:
        StartingPage n=new StartingPage();
        n.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_btnProfileLogout1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
      /* Set the Nimbus look and feel */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(UserForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UserForm().setVisible(true);
            }
        
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDocCredit;
    private javax.swing.JButton btnDocLoan;
    private javax.swing.JButton btnDocText;
    private javax.swing.JButton btnLinkCardControl;
    private javax.swing.JButton btnLinkSupport;
    private javax.swing.JButton btnLinkTransfer;
    private javax.swing.JButton btnLinkTravel;
    private javax.swing.JButton btnProfileLogout;
    private javax.swing.JButton btnProfileLogout1;
    private javax.swing.JCheckBox chkChangePasswordOpt;
    private javax.swing.JCheckBox chkViewLoginHistoryOpt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label;
    private javax.swing.JLabel lblCity;
    private javax.swing.JLabel lblNationalId;
    private javax.swing.JLabel lblProfileCheckingBalance;
    private javax.swing.JLabel lblProfileCheckingDetails;
    private javax.swing.JLabel lblProfileEmail;
    private javax.swing.JLabel lblProfileFullName;
    private javax.swing.JLabel lblProfilePhone;
    private javax.swing.JLabel lblProfileSavingsBalance;
    private javax.swing.JLabel lblProfileSavingsDetails;
    private javax.swing.JLabel lblProfileUsername;
    private javax.swing.JLabel lblUserFormHeader;
    private javax.swing.JTable tblProfileRecentTransactions;
    // End of variables declaration//GEN-END:variables
}
