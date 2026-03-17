// 최종 수정 버전
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class RoundedButton extends JButton {
    private int cornerRadius;
    public RoundedButton(String text, int cornerRadius) {
        super(text);
        this.cornerRadius = cornerRadius;
        setUI(new RoundedButtonUI(cornerRadius));   // button 컴포넌트 외관 설정
        setOpaque(false); // 배경을 투명하게 설정
    }

    // 모서리가 둥근 버튼 UI 클래스
    private static class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI { // 기존 버튼 동작/속성 재사용 위한 상속
        private int cornerRadius;

        public RoundedButtonUI(int cornerRadius) {
            this.cornerRadius = cornerRadius;
        }

        // 버튼의 모양을 변경하기 위한 메소드
        protected void paintButtonPressed(Graphics g, AbstractButton b) {
            // 버튼을 누르면 배경색을 어둡게 변경
            g.setColor(b.getBackground().darker());
            g.fillRoundRect(1, 1, b.getWidth()- 2, b.getHeight()- 2, cornerRadius, cornerRadius);
            super.paintButtonPressed(g, b);
        }

        public void paint(Graphics g, JComponent c) {
            // 버튼의 모양을 둥근 사각형으로 그림
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);    // antialiasing

            Shape shape = new RoundRectangle2D.Float(1, 1, c.getWidth() - 2, c.getHeight() - 2, cornerRadius, cornerRadius);

            // 버튼 색상
            g2.setColor(c.getBackground());
            g2.fill(shape);

            // 테두리 색상
            g2.setColor(c.getForeground());
            g2.setStroke(new BasicStroke(2));
            g2.draw(shape);
            g2.dispose();

            super.paint(g, c);
        }
    }
}