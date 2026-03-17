import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DogStatusScreen extends JFrame{
    private String dogName;
    private JLabel cleanlinessValueLabel;
    private JLabel fullnessValueLabel;
    private JLabel stressValueLabel;
    private JLabel intimacyValueLabel;
    private JTextArea statetxt;
    private Timer timer;
    private WalkingThread walkingScreen;
    private JPanel endingPanel;
    private JTextField endingmsg;
    private RoundedButton activityButton;


    public DogStatusScreen(String name) {
        dogName = name;
        setTitle("강아지 키우기 게임");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 상단 패널
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setLayout(null);

        // Ending 관련
        endingPanel = new JPanel();
        endingPanel.setLayout(null);
        endingPanel.setOpaque(false);
        endingPanel.setBounds(0, 0,700, 500);

        JLabel gameover = new JLabel("GAME OVER");
        gameover.setFont(new Font("Rix전자오락 3D", Font.PLAIN, 90));
        gameover.setBounds(140, 170, 500, 80);
        gameover.setForeground(new Color(214, 3, 3));

        Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
        endingmsg = new JTextField("");
        endingmsg.setEditable(false);
        endingmsg.setBackground(Color.WHITE);
        endingmsg.setHorizontalAlignment(JTextField.CENTER);
        endingmsg.setFont(new Font("Pretendard Medium", Font.PLAIN, 15));
        endingmsg.setBorder(border);
        endingmsg.setBounds(22, 400, 640, 40);

        RoundedButton exitBtn = new RoundedButton("종료하기", 20);
        exitBtn.setBorderPainted(false);
        exitBtn.setBackground(new Color(147, 204, 227));
        exitBtn.setBounds(500, 320, 124, 45);
        exitBtn.setFont(new Font("Pretendard Bold", Font.PLAIN, 19));
        exitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        ImageIcon grayDog = new ImageIcon("dog_170_G.png");
        JLabel grayDogL = new JLabel(grayDog);
        grayDogL.setHorizontalAlignment(JLabel.CENTER);
        grayDogL.setBounds(235, 180, 190, 190);

        endingPanel.add(gameover);
        endingPanel.add(grayDogL);
        endingPanel.add(exitBtn);
        endingPanel.add(endingmsg);
        topPanel.add(endingPanel);
        endingPanel.setVisible(false);

        // 강아지 이미지
        ImageIcon dogIcon = new ImageIcon("dog_170.png");
        JLabel dogLabel = new JLabel(dogIcon);
        dogLabel.setHorizontalAlignment(JLabel.CENTER);
        dogLabel.setBounds(235, 180, 190, 190);
        topPanel.add(dogLabel);

        // 앞에서 입력한 강아지 이름 뜨게 하기
        JLabel nameTitle = new JLabel("이름:");
        JLabel nameLabel = new JLabel(dogName);
        nameTitle.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 15));
        nameLabel.setFont(new Font("Pretendard Black", Font.PLAIN, 20));
        nameTitle.setBounds(30, 23, 80, 20);
        nameLabel.setBounds(30, 45, 180, 20);
        topPanel.add(nameTitle);
        topPanel.add(nameLabel);

        // 강아지 속마음 뜨는 textarea
        statetxt = new JTextArea("...", 18, 4);
        Border border1 = BorderFactory.createLineBorder(Color.BLACK, 1); // 테두리 스타일과 굵기 설정
        statetxt.setBounds(80, 100, 150, 100);
        statetxt.setBorder(border1);
        statetxt.setFont(new Font("Pretendard Medium", Font.PLAIN, 14));
        statetxt.setEditable(false);
        topPanel.add(statetxt);

        JPanel circles = new JPanel(){
            public void paintComponent(Graphics g){
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(Color.BLACK);
                g2.setStroke(new BasicStroke(2));
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);    // antialiasing
                g2.drawOval(2, 2, 20, 20);
                g2.drawOval(28, 28, 15, 15);
                g2.setColor(Color.WHITE);
                g2.fillOval(2, 2, 20, 20);
                g2.fillOval(28, 28, 15, 15);

            }
        };
        circles.setOpaque(false);
        circles.setBounds(240,165, 100, 100);
        topPanel.add(circles);


        // '활동하기' 버튼
        activityButton = new RoundedButton("활동하기", 20);
        activityButton.setBorderPainted(false);
        activityButton.setBackground(new Color(255, 214, 91));
        activityButton.setFont(new Font("Pretendard Bold", Font.PLAIN, 19));
        activityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openActivityOptionsWindow();
            }
        });

        activityButton.setBounds(280, 380, 124, 45);
        topPanel.add(activityButton);

        // 오른쪽 상단 상태 칸
        JPanel infoPanel = new JPanel(new GridLayout(4, 1, 0, 5));
        infoPanel.setPreferredSize(new Dimension(175, 0));

        JLabel cleanlinessLabel = new JLabel("청결도:");
        cleanlinessLabel.setBorder(border);
        cleanlinessLabel.setHorizontalAlignment(JLabel.CENTER);
        cleanlinessLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 13));
        infoPanel.add(cleanlinessLabel);

        cleanlinessValueLabel = new JLabel("50");
        cleanlinessValueLabel.setBorder(border);
        cleanlinessValueLabel.setHorizontalAlignment(JLabel.CENTER);
        cleanlinessValueLabel.setOpaque(true);
        cleanlinessValueLabel.setBackground(new Color(255, 255, 224));
        cleanlinessValueLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 14));
        infoPanel.add(cleanlinessValueLabel);

        JLabel intimacyLabel = new JLabel("친밀도:");
        intimacyLabel.setBorder(border);
        intimacyLabel.setHorizontalAlignment(JLabel.CENTER);
        intimacyLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 13));
        infoPanel.add(intimacyLabel);

        intimacyValueLabel = new JLabel("50");
        intimacyValueLabel.setBorder(border);
        intimacyValueLabel.setHorizontalAlignment(JLabel.CENTER);
        intimacyValueLabel.setOpaque(true);
        intimacyValueLabel.setBackground(new Color(255, 255, 224));
        intimacyValueLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 14));
        infoPanel.add(intimacyValueLabel);

        JLabel fullnessLabel = new JLabel("배부름:");
        fullnessLabel.setBorder(border);
        fullnessLabel.setHorizontalAlignment(JLabel.CENTER);
        fullnessLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 13));
        infoPanel.add(fullnessLabel);

        fullnessValueLabel = new JLabel("50");
        fullnessValueLabel.setBorder(border);
        fullnessValueLabel.setHorizontalAlignment(JLabel.CENTER);
        fullnessValueLabel.setOpaque(true);
        fullnessValueLabel.setBackground(new Color(255, 255, 224));
        fullnessValueLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 14));
        infoPanel.add(fullnessValueLabel);

        JLabel stressLabel = new JLabel("스트레스:");
        stressLabel.setBorder(border);
        stressLabel.setHorizontalAlignment(JLabel.CENTER);
        stressLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 13));
        infoPanel.add(stressLabel);

        stressValueLabel = new JLabel("50");
        stressValueLabel.setBorder(border);
        stressValueLabel.setHorizontalAlignment(JLabel.CENTER);
        stressValueLabel.setOpaque(true);
        stressValueLabel.setBackground(new Color(255, 255, 224));
        stressValueLabel.setFont(new Font("Pretendard Medium", Font.PLAIN, 14));
        infoPanel.add(stressValueLabel);
        infoPanel.setBounds(515, 20, 140, 160);

        topPanel.add(infoPanel);

        // 배경 이미지 설정
        JPanel bg = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bgImg = new ImageIcon("statbg.jpg");
                Image img = bgImg.getImage();
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        setContentPane(bg);

        // 프레임에 패널 추가
        bg.add(topPanel, BorderLayout.CENTER);
    }

    // 산책하기 화면으로 변환하기 위한 메소드
    public void switchToWalking(){
        walkingScreen = new WalkingThread();
        walkingScreen.setVisible(true);
        dispose();      // 상태 화면 닫기
        startTimer();
    }

    public void startTimer(){
        timer = new Timer(5000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                DogStatusScreen.this.setVisible(true);
                walkingScreen.setVisible(false);
            }
        });
        timer.start();
    }
    private void openActivityOptionsWindow() {
        JFrame activityOptionsFrame = new JFrame("활동 옵션");
        activityOptionsFrame.setSize(300, 200);
        activityOptionsFrame.setLocationRelativeTo(this);

        JPanel optionsPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel playLabel = new JLabel("놀아주기");
        playLabel.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 18));
        playLabel.setHorizontalAlignment(JLabel.CENTER);
        playLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        playLabel.setBackground(Color.WHITE);
        playLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '놀아주기' 라벨 클릭 이벤트
                openPlayWindow();
                activityOptionsFrame.dispose();
            }
        });
        optionsPanel.add(playLabel);

        JLabel manageLabel = new JLabel("관리하기");
        manageLabel.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 18));
        manageLabel.setHorizontalAlignment(JLabel.CENTER);
        manageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        manageLabel.setBackground(Color.white);
        manageLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '관리하기' 라벨 클릭 이벤트
                openCareWindow();
                activityOptionsFrame.dispose();
            }
        });
        optionsPanel.add(manageLabel);

        JLabel feedLabel = new JLabel("먹이주기");
        feedLabel.setFont(new Font("Pretendard SemiBold", Font.PLAIN, 18));
        feedLabel.setHorizontalAlignment(JLabel.CENTER);
        feedLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        feedLabel.setBackground(Color.white);
        feedLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // '먹이주기' 라벨 클릭 이벤트
                openFeedWindow();
                activityOptionsFrame.dispose();
            }
        });
        optionsPanel.add(feedLabel);

        // 배경 이미지 설정
        JPanel bg2 = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bgImg = new ImageIcon("menubg2.jpg");
                Image img = bgImg.getImage();
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        activityOptionsFrame.setContentPane(bg2);
        optionsPanel.setOpaque(false);
        bg2.add(optionsPanel);
        activityOptionsFrame.setVisible(true);
    }

    public void changeTxt(String s){
        statetxt.setText(s);
    }
    public void increaseIntimacyValue(int increment) {
        int currentValue = Integer.parseInt(intimacyValueLabel.getText());
        int newValue = currentValue + increment;
        if (newValue >= 100) newValue = 100;
        // Ending
        if (newValue <= 0){
            newValue = 0;
            endingmsg.setText("친밀도가 낮아 주민 신고로 경찰에 잡혀갔습니다.");
            activityButton.setVisible(false);
            endingPanel.setVisible(!endingPanel.isVisible());
            statetxt.setText("...");
        }
        intimacyValueLabel.setText(Integer.toString(newValue));
    }

    public void increaseCleanlinessValue(int increment) {
        int currentValue = Integer.parseInt(cleanlinessValueLabel.getText());
        int newValue = currentValue + increment;
        if (newValue >= 100) newValue = 100;
        // Ending
        if (newValue <= 0){
            newValue = 0;
            endingmsg.setText("청결도 수치 이상으로 강아지가 질병에 걸려 죽었습니다...");
            activityButton.setVisible(false);
            endingPanel.setVisible(!endingPanel.isVisible());
            statetxt.setText("...");
        }
        cleanlinessValueLabel.setText(Integer.toString(newValue));
    }


    public void increaseFullnessValue(int increment) {
        int currentValue = Integer.parseInt(fullnessValueLabel.getText());
        int newValue = currentValue + increment;
        if (newValue >= 100) newValue = 100;
        // Ending
        if (newValue <= 0){
            newValue = 0;
            endingmsg.setText("배고픔 수치 이상으로 강아지가 아사하였습니다...");
            activityButton.setVisible(false);
            endingPanel.setVisible(!endingPanel.isVisible());
            statetxt.setText("...");
        }
        fullnessValueLabel.setText(Integer.toString(newValue));
    }

    public void decreasestressValue(int decrement) {
        int currentValue = Integer.parseInt(stressValueLabel.getText());
        int newValue = currentValue + decrement;
        if (newValue <= 0)   newValue = 0;
        // Ending
        if (newValue >= 100){
            newValue = 100;
            endingmsg.setText("스트레스 과다로 강아지가 주인을 물었습니다.");
            activityButton.setVisible(false);
            endingPanel.setVisible(!endingPanel.isVisible());
            statetxt.setText("...");
        }
        stressValueLabel.setText(Integer.toString(newValue));
    }


    private void openPlayWindow() {
        // '놀아주기' 창 열기
        PlayWindow playWindow = new PlayWindow(this);
        playWindow.setVisible(true);
    }


    private void openCareWindow() {
        // '관리하기' 창 열기
        CareWindow careWindow = new CareWindow(this);
        careWindow.setVisible(true);
    }

    private void openFeedWindow() {
        // '먹이주기' 창 열기
        FeedWindow feedWindow = new FeedWindow(this);
        feedWindow.setVisible(true);
    }



    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DogStatusScreen statusScreen = new DogStatusScreen("입력된 이름");
            statusScreen.setVisible(true);
        });
    }
}