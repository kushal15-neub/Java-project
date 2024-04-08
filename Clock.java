import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

class Window extends JFrame {

    private JLabel heading;
    private JLabel clockLabel;

    private Font font = new Font(" ", Font.ITALIC, 35);

    Window() {
        setTitle("Clock");
        super.setSize(400, 400);
        super.setLocation(100, 200);
        this.createGUI();
        this.clock();
        super.setVisible(true);

    }

    public void createGUI() {
        heading = new JLabel(" My Clock ");
        clockLabel = new JLabel(" Clock ");
        heading.setFont(font);
        clockLabel.setFont(font);
        this.setLayout(new GridLayout(2, 1));
        this.add(heading);
        this.add(clockLabel);
    }

    public void clock() {
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // String dateTime=new Date().toString();
                String dateTime = new Date().toLocaleString();

                clockLabel.setText(dateTime);
            }
        });
        timer.start();
    }
}

public class Clock {
    public static void main(String[] args) {

        Window ob = new Window();
    }

}
