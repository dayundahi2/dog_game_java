import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CareWindow extends JFrame {

    private DogStatusScreen dogStatusScreen;

    public CareWindow(DogStatusScreen dogStatusScreen) {
        this.dogStatusScreen = dogStatusScreen;
        setTitle("관리하기");
        setSize(300, 200);
        setLocationRelativeTo(null);


        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(null);

        RoundedButton cutButton = new RoundedButton("털깎기", 20);
        cutButton.setBorderPainted(false);
        cutButton.setBackground(new Color(255, 255, 255));
        cutButton.setBounds(20, 18, 240, 55);
        cutButton.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 20));
        cutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // '털깎기' 버튼 클릭 이벤트
                cutDog();
                dispose(); // 창 닫기
            }
        });
        optionsPanel.add(cutButton);

        RoundedButton washButton = new RoundedButton("목욕하기", 20);
        washButton.setBorderPainted(false);
        washButton.setBackground(new Color(255, 255, 255));
        washButton.setBounds(20, 90, 240, 55);
        washButton.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 20));
        washButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // '목욕하기' 버튼 클릭 이벤트
                washDog();
                dispose(); // 창 닫기
            }
        });
        optionsPanel.add(washButton);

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

    private void cutDog() {
        // 털깎기 동작 추가
        dogStatusScreen.changeTxt("털 깎았더니 예뻐져서\n기분 좋다!!");
        System.out.println("털깎기 동작 수행");
        dogStatusScreen.increaseCleanlinessValue(10);
        dogStatusScreen.decreasestressValue(10);
        dogStatusScreen.increaseFullnessValue(-10);
        dogStatusScreen.increaseIntimacyValue(-10);
    }

    private void washDog() {
        // 목욕하기 동작 추가
        dogStatusScreen.changeTxt("목욕했더니 개운하다!");
        System.out.println("목욕하기 동작 수행");
        dogStatusScreen.increaseCleanlinessValue(10);
        dogStatusScreen.decreasestressValue(20);
        dogStatusScreen.increaseFullnessValue(-10);
        dogStatusScreen.increaseIntimacyValue(-10);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DogStatusScreen dogStatusScreen = new DogStatusScreen("강아지");
            CareWindow careWindow = new CareWindow(dogStatusScreen);
            careWindow.setVisible(true);
        });
    }
}