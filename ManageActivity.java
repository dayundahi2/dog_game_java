// ManageActivity.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ManageActivity extends JFrame {
    private DogStatusScreen parentScreen;

    public ManageActivity(DogStatusScreen parent) {
        parentScreen = parent;
        setTitle("관리하기");
        setSize(300, 200);
        setLocationRelativeTo(parentScreen);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 0, 10));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel haircutLabel = new JLabel("털깎기");
        haircutLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        haircutLabel.setHorizontalAlignment(JLabel.CENTER);
        haircutLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        haircutLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '털깎기' 라벨 클릭 이벤트
                parentScreen.groomDog("털깎기");
                dispose();
            }
        });
        optionsPanel.add(haircutLabel);

        JLabel bathLabel = new JLabel("목욕하기");
        bathLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        bathLabel.setHorizontalAlignment(JLabel.CENTER);
        bathLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        bathLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '목욕하기' 라벨 클릭 이벤트
                parentScreen.groomDog("목욕하기");
                dispose();
            }
        });
        optionsPanel.add(bathLabel);

        JLabel brushLabel = new JLabel("양치하기");
        brushLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        brushLabel.setHorizontalAlignment(JLabel.CENTER);
        brushLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        brushLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '양치하기' 라벨 클릭 이벤트
                parentScreen.groomDog("양치하기");
                dispose();
            }
        });
        optionsPanel.add(brushLabel);

        JLabel nailTrimLabel = new JLabel("발톱깎기");
        nailTrimLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        nailTrimLabel.setHorizontalAlignment(JLabel.CENTER);
        nailTrimLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        nailTrimLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '발톱깎기' 라벨 클릭 이벤트
                parentScreen.groomDog("발톱깎기");
                dispose();
            }
        });
        optionsPanel.add(nailTrimLabel);

        setContentPane(optionsPanel);
        setVisible(true);
    }
}
