// PlayActivity.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PlayActivity extends JFrame {
    private DogStatusScreen parentScreen;

    public PlayActivity(DogStatusScreen parent) {
        parentScreen = parent;
        setTitle("놀아주기");
        setSize(300, 200);
        setLocationRelativeTo(parentScreen);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel optionsPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel trainLabel = new JLabel("훈련시키기");
        trainLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        trainLabel.setHorizontalAlignment(JLabel.CENTER);
        trainLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        trainLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '훈련시키기' 라벨 클릭 이벤트
                parentScreen.trainDog();
                dispose();
            }
        });
        optionsPanel.add(trainLabel);

        JLabel walkLabel = new JLabel("산책하기");
        walkLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        walkLabel.setHorizontalAlignment(JLabel.CENTER);
        walkLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        walkLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '산책하기' 라벨 클릭 이벤트
                parentScreen.walkDog();
                dispose();
            }
        });
        optionsPanel.add(walkLabel);

        setContentPane(optionsPanel);
        setVisible(true);
    }
}
