import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FeedWindow extends JFrame {

    private DogStatusScreen dogStatusScreen;

    public FeedWindow(DogStatusScreen dogStatusScreen) {
        this.dogStatusScreen = dogStatusScreen;
        setTitle("먹이주기");
        setSize(300, 200);
        setLocationRelativeTo(null);

        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(null);

        RoundedButton foodButton = new RoundedButton("사료", 20);
        foodButton.setBorderPainted(false);
        foodButton.setBackground(new Color(255, 255, 255));
        foodButton.setBounds(20, 18, 240, 55);
        foodButton.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 20));
        foodButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // '사료' 버튼 클릭 이벤트
                foodDog();
                dispose(); // 창 닫기
            }
        });
        optionsPanel.add(foodButton);

        RoundedButton specialButton = new RoundedButton("간식", 20);
        specialButton.setBorderPainted(false);
        specialButton.setBackground(new Color(255, 255, 255));
        specialButton.setBounds(20, 90, 240, 55);
        specialButton.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 20));
        specialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // '간식' 버튼 클릭 이벤트
                specialDog();
                dispose(); // 창 닫기
            }
        });
        optionsPanel.add(specialButton);

        // 배경 이미지 설정
        JPanel bg = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bgImg = new ImageIcon("menubg.jpg");
                Image img = bgImg.getImage();
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        setContentPane(bg);
        optionsPanel.setOpaque(false);
        bg.add(optionsPanel);

    }

    private void foodDog() {
        // 사료 동작 추가
        dogStatusScreen.changeTxt("사료 맛있다 멍!");
        System.out.println("사료 동작 수행");
        dogStatusScreen.increaseFullnessValue(10);
        dogStatusScreen.decreasestressValue(-20);
        dogStatusScreen.increaseCleanlinessValue(-10);

    }

    private void specialDog() {
        // 간식 동작 추가
        dogStatusScreen.changeTxt("간식!!!!♡");
        System.out.println("간식 동작 수행");
        dogStatusScreen.increaseFullnessValue(10);
        dogStatusScreen.decreasestressValue(-20);
        dogStatusScreen.increaseCleanlinessValue(-10);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DogStatusScreen dogStatusScreen = new DogStatusScreen("강아지");
            FeedWindow feedWindow = new FeedWindow(dogStatusScreen);
            feedWindow.setVisible(true);
        });
    }
}