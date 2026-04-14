import javax.swing.*;

public class SimpleTest {
    private JPanel panel1;
    private JLabel myLabel;
    private JButton actionButton;

    public SimpleTest() {
        actionButton.addActionListener(e -> myLabel.setText("no siema" +""));
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("SimpleTest");
        frame.setContentPane(new SimpleTest().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        frame.setSize(600, 400);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}