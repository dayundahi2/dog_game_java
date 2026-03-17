// FeedActivity.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FeedActivity extends JFrame {
    private DogStatusScreen parentScreen;

    public FeedActivity(DogStatusScreen parent) {
        parentScreen = parent;
        setTitle("먹이주기");
        setSize(300, 200);
        setLocationRelativeTo(parentScreen);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel optionsPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel dryFoodLabel = new JLabel("사료");
        dryFoodLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        dryFoodLabel.setHorizontalAlignment(JLabel.CENTER);
        dryFoodLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        dryFoodLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '사료' 라벨 클릭 이벤트
                parentScreen.feedDog("사료");
                dispose();
            }
        });
        optionsPanel.add(dryFoodLabel);

        JLabel treatLabel = new JLabel("간식");
        treatLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        treatLabel.setHorizontalAlignment(JLabel.CENTER);
        treatLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        treatLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '간식' 라벨 클릭 이벤트
                parentScreen.feedDog("간식");
                dispose();
            }
        });
        optionsPanel.add(treatLabel);

        JLabel specialFoodLabel = new JLabel("특식");
        specialFoodLabel.setFont(new Font("휴먼매직체", Font.PLAIN, 20));
        specialFoodLabel.setHorizontalAlignment(JLabel.CENTER);
        specialFoodLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        specialFoodLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '특식' 라벨 클릭 이벤트
                parentScreen.feedDog("특식");
                dispose();
            }
        });
        optionsPanel.add(specialFoodLabel);

        setContentPane(optionsPanel);
        setVisible(true);
    }
}
