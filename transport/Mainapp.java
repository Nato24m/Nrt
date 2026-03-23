package transport;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Mainapp extends JFrame {
    private JPanel panel1;
    private JButton linkStartButton;
    private JLabel logoLabel;

    public Mainapp() {
        setContentPane(panel1);
        setTitle("TransportCalculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // ✅ ใส่รูป + ปรับขนาด (ใช้ path แบบง่าย)
        ImageIcon icon = new ImageIcon("src/transport/TNI.jpg");
        Image img = icon.getImage().getScaledInstance(1910, 900, Image.SCALE_SMOOTH);
        logoLabel.setIcon(new ImageIcon(img));

        // จัดให้อยู่กลาง (สวยขึ้น)
        logoLabel.setHorizontalAlignment(JLabel.CENTER);

        // ปุ่มกดไปหน้าใหม่
        linkStartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SelectTransport st = new SelectTransport();
                st.setVisible(true);
                dispose();
            }
        });
    }

    public static void main(String[] args) {
        new Mainapp().setVisible(true);
    }
}