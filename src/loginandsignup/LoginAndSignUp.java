
package loginandsignup;


public class LoginAndSignUp extends javax.swing.JFrame {

    
    public LoginAndSignUp() {
        initComponents();
    }
// NetBeans generated method
    private void initComponents() {
        // This is usually handled by the NetBeans Design tab
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    }
    public static void main(String args[]) {
        // Set Look and Feel to Nimbus for a modern look
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(LoginAndSignUp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Launch the Login Frame */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Login LoginFrame = new Login();
                LoginFrame.setVisible(true);
                LoginFrame.pack();
                LoginFrame.setLocationRelativeTo(null); // Centers the window
            }
        });
    }
}
      