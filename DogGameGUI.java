import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DogGameGUI extends JFrame {
    private JTextField nameTextField;

    public DogGameGUI() {
        setTitle("강아지 키우기 게임");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
        // 상단 패널
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setLayout(new BorderLayout());

        // "강아지 키우기" 라벨
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("강아지 키우기");
        titleLabel.setFont(new Font("Rix전자오락 3D", Font.PLAIN, 37));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titlePanel.add(titleLabel, BorderLayout.SOUTH);
        titlePanel.setPreferredSize(new Dimension(700, 100));
        topPanel.add(titlePanel, BorderLayout.NORTH);

        // 강아지 이미지
        ImageIcon dogIcon = new ImageIcon("dog.png");
        JLabel dogLabel = new JLabel(dogIcon);
        dogLabel.setHorizontalAlignment(JLabel.CENTER);
        topPanel.add(dogLabel, BorderLayout.CENTER);

        // 이름 입력란
        nameTextField = new JTextField("이름을 입력해주세요");
        nameTextField.setHorizontalAlignment(JTextField.CENTER);
        nameTextField.setFont(new Font("Pretendard Medium", Font.PLAIN, 13));

        // 텍스트 필드 테두리 설정
        Border border = BorderFactory.createLineBorder(Color.BLACK, 2); // 테두리 스타일과 굵기 설정
        nameTextField.setBorder(border);

        // 체크 버튼
        JButton checkButton = new RoundedButton("확인", 20);
        checkButton.setBorderPainted(false);
        checkButton.setBackground(new Color(255, 214, 91));
        checkButton.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 13));
        checkButton.setPreferredSize(new Dimension(60, 30)); // 버튼 크기 설정

        // '확인' 버튼 클릭 시 동작 추가
        checkButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String name = nameTextField.getText();
                DogStatusScreen statusScreen = new DogStatusScreen(name);
                statusScreen.setVisible(true);
                dispose();
            }
        });

        // 이름 입력 패널
        JPanel namePanel = new JPanel(new BorderLayout());
        namePanel.add(nameTextField, BorderLayout.CENTER);
        namePanel.add(checkButton, BorderLayout.EAST);
        namePanel.setPreferredSize(new Dimension(700, 35));
        topPanel.add(namePanel, BorderLayout.SOUTH);

        // 배경 이미지 설정
        JPanel bg = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bgImg = new ImageIcon("background.jpg");
                Image img = bgImg.getImage();
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        setContentPane(bg);

        // 프레임에 패널 추가
        bg.add(topPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DogGameGUI gameGUI = new DogGameGUI();
            gameGUI.setVisible(true);
        });
    }
}