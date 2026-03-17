import javax.swing.*;
import java.awt.*;

public class WalkingThread extends JFrame {
    private JPanel mainPanel;
    private Image dog;
    private Image cloud;
    private int dogX = 100;
    private int cloudX = 400;

    public WalkingThread(){
        setTitle("강아지 키우기 게임");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 배경 이미지 설정
        JPanel bg = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bgImg = new ImageIcon("walking2.jpg");
                Image img = bgImg.getImage();
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        setContentPane(bg);

        // 패널 생성 for image moving
        mainPanel = new JPanel(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.drawImage(cloud, cloudX, 15, null);
                g.drawImage(dog, dogX, 280, null);
            }
        };
        mainPanel.setOpaque(false);

        // 이미지 생성
        dog = new ImageIcon("dog_140.png").getImage();
        cloud = new ImageIcon("cloud.png").getImage();

        bg.add(mainPanel, BorderLayout.CENTER);

        // thread
        Thread dogThread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (dogX < getWidth()){
                    dogX += 1;
                    mainPanel.repaint();
                    try {
                        Thread.sleep(10);
                    }catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
            }
        });

        Thread cloudThread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (cloudX > -120){
                    cloudX -= 1;
                    mainPanel.repaint();
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
            }
        });

        cloudThread.start();
        dogThread.start();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                WalkingThread walking = new WalkingThread();
                walking.setVisible(true);
            }
        });
    }
}