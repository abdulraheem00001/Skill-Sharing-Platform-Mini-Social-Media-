import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

public class Utility {
    static void customizeBtn(JButton button, int width, int height, Color bgColor, Color fgColor, Font font, Color enterColor, Color leaveColor) {
        button.setPreferredSize(new Dimension(width, height));
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(font);
        button.setFocusable(false);
        button.setBorder(null);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(enterColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(leaveColor);
            }
        });
    }

    static void customizeLabel(JLabel label, Font font, Color fgColor) {
        label.setFont(font);
        label.setForeground(fgColor);
    }

    static void customizeTextField(JTextField textField, int width, int height, Color bgColor, Font font, Color fgColor, Color cColor) {
        textField.setPreferredSize(new Dimension(width, height));
        textField.setBackground(bgColor);
        textField.setFont(font);
        textField.setForeground(fgColor);
        textField.setCaretColor(cColor);
        textField.setHorizontalAlignment(JTextField.CENTER);
    }

    static void customizeTextArea(JTextArea textArea, int width, int height, Color bgColor, Font font, Color fgColor, Color cColor) {
        textArea.setPreferredSize(new Dimension(width, height));
        textArea.setBackground(bgColor);
        textArea.setFont(font);
        textArea.setForeground(fgColor);
        textArea.setCaretColor(cColor);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
    }

    public static ArrayList<String> makeArrayListOfString(String skills) {

        ArrayList<String> Skills = new ArrayList<String>();
        String temp = "";

        for (int i = 0; i < skills.length(); i++) {
            if (skills.charAt(i) == ',') {
                Skills.add(temp);
                temp = "";
            } else {
                temp += skills.charAt(i);
            }
        }

        Skills.add(temp);

        return Skills;
    }

    public static String convertToUpperCase(String skills) {

        String newString = "";

        for (int i = 0; i < skills.length(); i++) {
            if ((int) skills.charAt(i) >= 97 && (int) skills.charAt(i) <= 122) {
                newString += (char) ((int) skills.charAt(i) - 32);
            } else {
                newString += skills.charAt(i);
            }
        }

        return newString;
    }

    public static String convertFirstCharOfEachWordToUpperCase(String skills) {

        String temp = "";

        for (int i = 0; i < skills.length(); i++) {
            if ((int) skills.charAt(i) >= 65 && (int) skills.charAt(i) <= 90) {
                temp += (char) ((int) skills.charAt(i) + 32);
            } else {
                temp += skills.charAt(i);
            }
        }

        String newString = "";
        boolean isGap = false;

        for (int j = 0; j < temp.length(); j++) {

            if (j == 0) {
                newString += (char) ((int) temp.charAt(j) - 32);
            } else if (isGap) {
                newString += (char) ((int) temp.charAt(j) - 32);
                isGap = false;
            } else if (skills.charAt(j) == ' ') {
                isGap = true;
                newString += temp.charAt(j);
            } else {
                newString += temp.charAt(j);
            }
        }

        return newString;
    }
}
