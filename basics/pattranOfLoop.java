package basics;
// import javax.swing.*;
// import java.awt.*;
// public class pattranOfLoop extends JPanel {
//     @Override
//        protected void paintComponent(Graphics g) {
//         super.paintComponent(g);

//               // Background color
//         setBackground(new Color(10, 30, 60)); // dark blue

//         // Star color (pink)
//         g.setColor(Color.PINK);
//         int rows = 5;
//         int columns = 100;

//           int startX = 50;
//         int startY = 80;
//         int gap = 10;
//           for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < columns; j++) {

//                 int x = startX + j * gap;
//                 int y = startY + i * gap;

//                 g.drawString("*", x, y);
//             }
//         }
//           // Title text
//         g.setColor(Color.WHITE);
//         g.setFont(new Font("Arial", Font.BOLD, 20));
//         g.drawString("1. Print the pattern", 50, 40);
//        }

//     public static void main(String[] args) {
//            JFrame frame = new JFrame("Pattern Window");
//         pattranOfLoop panel = new pattranOfLoop();

//         frame.add(panel);
//         frame.setSize(400, 400);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setVisible(true);
//     }
// }