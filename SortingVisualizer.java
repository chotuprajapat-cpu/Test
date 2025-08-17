import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SortingVisualizer extends JPanel {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 400;
    private int[] array;
    private String sortType;

    public SortingVisualizer(String sortType) {
        this.sortType = sortType;
        array = new int[100];
        Random rand = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(HEIGHT);
        }

        new Thread(() -> {
            try {
                if (sortType.equalsIgnoreCase("bubble")) {
                    bubbleSort();
                } else {
                    insertionSort();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);
        g.setColor(Color.green);
        for (int i = 0; i < array.length; i++) {
            g.fillRect(i * (WIDTH / array.length), HEIGHT - array[i], WIDTH / array.length - 2, array[i]);
        }
    }

    private void bubbleSort() throws InterruptedException {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    swap(j, j + 1);
                    repaint();
                    Thread.sleep(20); // wpwp
                }
            }
        }
    }

    private void insertionSort() throws InterruptedException {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
                repaint();
                Thread.sleep(20);
            }
            array[j + 1] = key;
            repaint();
            Thread.sleep(20);
        }
    }

    private void swap(int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void createAndShowGUI(String sortType) {
        JFrame frame = new JFrame("Sorting Visualizer - " + sortType);
        SortingVisualizer panel = new SortingVisualizer(sortType);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
       // Change to "insertion" to see insertion sort
        createAndShowGUI("insertion");
    }
}
