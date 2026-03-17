import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PlayWindow extends JFrame {

    private DogStatusScreen dogStatusScreen;

    public PlayWindow(DogStatusScreen dogStatusScreen) {
        this.dogStatusScreen = dogStatusScreen;
        setTitle("놀아주기");
        setSize(300, 200);
        setLocationRelativeTo(null);

        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(null);

        RoundedButton trainButton = new RoundedButton("훈련시키기", 20);
        trainButton.setBorderPainted(false);
        trainButton.setBackground(new Color(255, 255, 255));
        trainButton.setBounds(20, 18, 240, 55);
        trainButton.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 20));
        trainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // '훈련시키기' 버튼 클릭 이벤트
                trainDog();
                dispose(); // 창 닫기
            }
        });
        optionsPanel.add(trainButton);

        RoundedButton walkButton = new RoundedButton("산책하기", 20);
        walkButton.setBorderPainted(false);
        walkButton.setBackground(new Color(255, 255, 255));
        walkButton.setBounds(20, 90, 240, 55);
        walkButton.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 20));
        walkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // '산책하기' 버튼 클릭 이벤트
                dogStatusScreen.switchToWalking();
                takeDogForWalk();
                dispose(); // 창 닫기
            }
        });
        optionsPanel.add(walkButton);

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

    private void trainDog() {
        // 훈련시키기 동작 추가
        dogStatusScreen.changeTxt("즐거운 훈련 시간!");
        System.out.println("훈련시키기 동작 수행");
        dogStatusScreen.increaseIntimacyValue(10);
        dogStatusScreen.increaseCleanlinessValue(-10);
        dogStatusScreen.increaseFullnessValue(-10);
    }

    private void takeDogForWalk() {
        // 산책하기 동작 추가
        dogStatusScreen.changeTxt("재미있는 산책!!!!!\n산책 좋다 멍!");
        System.out.println("산책하기 동작 수행");
        dogStatusScreen.increaseIntimacyValue(10);
        dogStatusScreen.decreasestressValue(-30);
        dogStatusScreen.increaseCleanlinessValue(-10);
        dogStatusScreen.increaseFullnessValue(-10);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DogStatusScreen dogStatusScreen = new DogStatusScreen("강아지 키우기");
            PlayWindow playWindow = new PlayWindow(dogStatusScreen);
            playWindow.setVisible(true);
        });
    }
}