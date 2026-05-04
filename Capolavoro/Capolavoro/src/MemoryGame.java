//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class MemoryGame extends JFrame implements ActionListener {

    private JPanel p;
    private JButton[] bottoni = new JButton[8];
    private int[] valori = new int[8];

    private JButton prima = null;
    private JButton seconda = null;

    public MemoryGame() {
        super("Memory Game");

        p = new JPanel();
        p.setLayout(new GridLayout(2, 4));

        ArrayList<Integer> temp = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            temp.add(i);
            temp.add(i);
        }
        Collections.shuffle(temp);

        for (int i = 0; i < 8; i++) {
            valori[i] = temp.get(i);

            bottoni[i] = new JButton("");
            bottoni[i].addActionListener(this);

            p.add(bottoni[i]);
        }

        add(p);

        setSize(400, 300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton b = (JButton) e.getSource();

        int index = -1;
        for (int i = 0; i < 8; i++) {
            if (bottoni[i] == b) {
                index = i;
                break;
            }
        }

        if (!b.getText().equals("")) return;

        b.setText(String.valueOf(valori[index]));

        if (prima == null) {
            prima = b;
        } else if (seconda == null) {
            seconda = b;

            if (!prima.getText().equals(seconda.getText())) {

                Timer t = new Timer(500, new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        prima.setText("");
                        seconda.setText("");
                        prima = null;
                        seconda = null;
                    }
                });

                t.setRepeats(false);
                t.start();

            } else {
                prima = null;
                seconda = null;
            }
        }
    }

    public static void main(String[] args) {
        new MemoryGame();
    }
}