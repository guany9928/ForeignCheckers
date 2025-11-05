package foreignCheckers;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GameSelectionPanel extends JPanel implements ActionListener {
    private JButton flipChessBtn;
    private JButton breakoutBtn;
    private MainFrame mainFrame;

    public GameSelectionPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new GridLayout(2, 1, 20, 20));
        setBackground(Color.LIGHT_GRAY);

        flipChessBtn = new JButton("Flip Chess");
        flipChessBtn.setFont(new Font("Dialog", Font.BOLD, 24));
        flipChessBtn.addActionListener(this);
        add(flipChessBtn);

        breakoutBtn = new JButton("Breakout");
        breakoutBtn.setFont(new Font("Dialog", Font.BOLD, 24));
        breakoutBtn.addActionListener(this);
        add(breakoutBtn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == flipChessBtn) {
            mainFrame.startFlipChess();
        } else if (e.getSource() == breakoutBtn) {
            mainFrame.startBreakout();
        }
    }
}