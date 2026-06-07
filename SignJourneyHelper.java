import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class SignJourneyHelper {

    private JFrame frame;
    private ImagePanel imagePanel;

    // Regular app pages
    private int currentPage = 0;

    // Sign-learning pages
    private int currentSignPage = 0;
    private boolean learningSigns = false;

    private String[] pages = {
            "SignJourneyHelper/images/welcome.png",     // 0
            "SignJourneyHelper/images/intro.png",       // 1
            "SignJourneyHelper/images/click-menu.png",  // 2
            "SignJourneyHelper/images/help.png",        // 3
            "SignJourneyHelper/images/home.png",        // 4
            "SignJourneyHelper/images/menu.png"         // 5
    };

    private String[] signPages = {
            "SignJourneyHelper/images/hello.png",
            "SignJourneyHelper/images/school.png",
            "SignJourneyHelper/images/please.png",
            "SignJourneyHelper/images/thank-you.png",
            "SignJourneyHelper/images/sorry.png"
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SignJourneyHelper().start();
        });
    }

    public void start() {
        frame = new JFrame("Sign Journey Accessibility Helper");
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        imagePanel = new ImagePanel(pages[currentPage]);
        imagePanel.setLayout(null);

        imagePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
        });

        frame.setContentPane(imagePanel);
        frame.setVisible(true);
    }

    private void handleClick(int x, int y) {
        System.out.println("Clicked at: x=" + x + ", y=" + y);

        /*
         * MODE 1: Learning sign pages
         * This runs only after the user clicks "Learn an ASL Sign"
         */
        if (learningSigns) {

            // X button: return to menu page
            if (x >= 930 && x <= 990 && y >= 10 && y <= 70) {
                learningSigns = false;
                currentPage = 5;
                changePage();
                return;
            }

            // "next" text on the right side
            if (x >= 740 && x <= 900 && y >= 240 && y <= 330) {
                nextSignPage();
                return;
            }

            // "back" text on the right side
            if (x >= 740 && x <= 900 && y >= 395 && y <= 490) {
                previousSignPage();
                return;
            }

            // Left arrow icon near top
            if (x >= 230 && x <= 285 && y >= 70 && y <= 135) {
                previousSignPage();
                return;
            }

            // Right arrow icon near top
            if (x >= 290 && x <= 350 && y >= 70 && y <= 135) {
                nextSignPage();
                return;
            }

            return;
        }

        /*
         * MODE 2: Intro pages
         * Click anywhere to move through welcome, intro, instruction, help instruction
         */
        if (currentPage >= 0 && currentPage <= 3) {
            currentPage++;
            changePage();
            return;
        }

        /*
         * MODE 3: Home page
         */
        if (currentPage == 4) {

            // Computer screen hit box: go to menu
            if (x >= 570 && x <= 890 && y >= 250 && y <= 430) {
                currentPage = 5;
                changePage();
                return;
            }

            // Sign Journey logo/help hit box: show help popup
            if (x >= 40 && x <= 320 && y >= 100 && y <= 350) {
                showHelpPopup();
                return;
            }

            // Cactus hit box: optional encouragement popup
            if (x >= 380 && x <= 520 && y >= 370 && y <= 540) {
                JOptionPane.showMessageDialog(
                        frame,
                        "You are doing great! Keep learning and making spaces more accessible.",
                        "Encouragement",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }
        }

        /*
         * MODE 4: Menu page
         */
        if (currentPage == 5) {

            // 1) Learn an ASL Sign
            if (x >= 100 && x <= 700 && y >= 220 && y <= 270) {
                startLearningSigns();
                return;
            }

            // 2) Take an ASL Quiz
            if (x >= 100 && x <= 700 && y >= 280 && y <= 330) {
                showQuiz();
                return;
            }

            // 3) Check Event Accessibility
            if (x >= 100 && x <= 760 && y >= 340 && y <= 405) {
                showAccessibilityChecker();
                return;
            }

            // 4) Learn a Deaf Culture Tip
            if (x >= 100 && x <= 820 && y >= 425 && y <= 485) {
                showCultureTip();
                return;
            }

            // X button in the top-right corner of menu image: return to home
            if (x >= 930 && x <= 990 && y >= 10 && y <= 70) {
                currentPage = 4;
                changePage();
                return;
            }
        }
    }

    private void changePage() {
        learningSigns = false;
        imagePanel.setImage(pages[currentPage]);
        imagePanel.repaint();
    }

    private void startLearningSigns() {
        learningSigns = true;
        currentSignPage = 0;
        imagePanel.setImage(signPages[currentSignPage]);
        imagePanel.repaint();
    }

    private void nextSignPage() {
        if (currentSignPage < signPages.length - 1) {
            currentSignPage++;
            imagePanel.setImage(signPages[currentSignPage]);
            imagePanel.repaint();
        } else {
            JOptionPane.showMessageDialog(
                    frame,
                    "You reached the last sign!",
                    "Sign Journey",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void previousSignPage() {
        if (currentSignPage > 0) {
            currentSignPage--;
            imagePanel.setImage(signPages[currentSignPage]);
            imagePanel.repaint();
        } else {
            JOptionPane.showMessageDialog(
                    frame,
                    "This is the first sign!",
                    "Sign Journey",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void showHelpPopup() {
        JOptionPane.showMessageDialog(
                frame,
                "Help Pointers:\n\n" +
                        "Click the computer screen to open the main menu.\n" +
                        "Click the Sign Journey logo area for help.\n" +
                        "On the menu page, click an activity to begin.\n" +
                        "On the sign-learning pages, click next, back, or X.",
                "Help",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showQuiz() {
        String answer = JOptionPane.showInputDialog(
                frame,
                "ASL Quiz:\n\n" +
                        "Which sign is often used to greet someone?\n\n" +
                        "A) Hello\n" +
                        "B) Chair\n" +
                        "C) Apple\n\n" +
                        "Type A, B, or C:"
        );

        if (answer == null) {
            return;
        }

        if (answer.equalsIgnoreCase("A")) {
            JOptionPane.showMessageDialog(frame, "Correct! Great job!");
        } else {
            JOptionPane.showMessageDialog(frame, "Not quite. The correct answer is A) Hello.");
        }
    }

    private void showAccessibilityChecker() {
        int score = 0;

        int captions = JOptionPane.showConfirmDialog(
                frame,
                "Does the event provide captions?",
                "Accessibility Check",
                JOptionPane.YES_NO_OPTION
        );
        if (captions == JOptionPane.YES_OPTION) {
            score++;
        }

        int interpreter = JOptionPane.showConfirmDialog(
                frame,
                "Does the event provide an ASL interpreter or interpreter information?",
                "Accessibility Check",
                JOptionPane.YES_NO_OPTION
        );
        if (interpreter == JOptionPane.YES_OPTION) {
            score++;
        }

        int lighting = JOptionPane.showConfirmDialog(
                frame,
                "Is the lighting clear enough to see signs and faces?",
                "Accessibility Check",
                JOptionPane.YES_NO_OPTION
        );
        if (lighting == JOptionPane.YES_OPTION) {
            score++;
        }

        int contact = JOptionPane.showConfirmDialog(
                frame,
                "Is there a clear contact person for accommodation requests?",
                "Accessibility Check",
                JOptionPane.YES_NO_OPTION
        );
        if (contact == JOptionPane.YES_OPTION) {
            score++;
        }

        String message;

        if (score == 4) {
            message = "This event looks very accessible!";
        } else if (score >= 2) {
            message = "This event has some accessibility supports, but it could be improved.";
        } else {
            message = "This event may not be very accessible yet.\n\n" +
                    "Captions, interpreters, clear lighting, and accommodation contacts would help.";
        }

        JOptionPane.showMessageDialog(frame, message);
    }

    private void showCultureTip() {
        JOptionPane.showMessageDialog(
                frame,
                "Deaf Culture Tip:\n\n" +
                        "Do not say someone is \"hearing impaired\" unless they use that term for themselves.\n" +
                        "Many people prefer Deaf, deaf, or Hard of Hearing.",
                "Deaf Culture Tip",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}

class ImagePanel extends JPanel {

    private Image backgroundImage;

    public ImagePanel(String imagePath) {
        setImage(imagePath);
    }

    public void setImage(String imagePath) {
        ImageIcon icon = new ImageIcon(imagePath);

        if (icon.getIconWidth() == -1) {
            System.out.println("Could not find image: " + imagePath);
        } else {
            System.out.println("Loaded image: " + imagePath);
        }

        backgroundImage = icon.getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}