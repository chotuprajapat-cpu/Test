import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class InsertionSortVisualizer extends JPanel {

    private int[] array;
    private int currentIndex = 1, comparingIndex = 0;
    private boolean sorting = true;

    public InsertionSortVisualizer(int size) {
        array = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++)
            array[i] = rand.nextInt(400) + 50;

        Timer timer = new Timer(100, e -> {
            if (sorting) {
                sortStep();
                repaint();
            }
        });
        timer.start();
    }

    private void sortStep() {
        if (currentIndex >= array.length) {
            sorting = false;
            return;
        }

        int key = array[currentIndex];
        comparingIndex = currentIndex - 1;

        while (comparingIndex >= 0 && array[comparingIndex] > key) {
            array[comparingIndex + 1] = array[comparingIndex];
            comparingIndex--;
        }
        array[comparingIndex + 1] = key;
        currentIndex++;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);
        for (int i = 0; i < array.length; i++) {
            if (i == currentIndex)
                g.setColor(Color.GREEN);
            else if (i <= comparingIndex + 1)
                g.setColor(Color.RED);
            else
                g.setColor(Color.WHITE);
            g.fillRect(i * 20 + 10, getHeight() - array[i], 15, array[i]);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Insertion Sort Visualizer");
        InsertionSortVisualizer panel = new InsertionSortVisualizer(30);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setContentPane(panel);
        frame.setVisible(true);
    }
}

