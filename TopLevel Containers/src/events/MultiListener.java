/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package events;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class MultiListener extends JPanel implements ActionListener {
    JTextArea topTextArea;
    JTextArea bottomTextArea;
    JButton button1, button2;
    final static String newline = "\n";

    public MultiListener() {
        super(new BorderLayout());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 0));
        button1 = new JButton("Blah blah blah");
        button2 = new JButton("You don't say!");
        buttonPanel.add(button1);
        buttonPanel.add(button2);
        add(buttonPanel, BorderLayout.PAGE_START);

        topTextArea = new JTextArea();
        topTextArea.setEditable(false);
        bottomTextArea = new JTextArea();
        bottomTextArea.setEditable(false);

        JPanel textPanel = new JPanel(new GridLayout(0, 1));
        textPanel.add(new JScrollPane(topTextArea));
        textPanel.add(new JScrollPane(bottomTextArea));
        textPanel.setPreferredSize(new Dimension(400, 200));
        add(textPanel, BorderLayout.CENTER);

        // Registro de listeners
        button1.addActionListener(this);                               // MultiListener
        button2.addActionListener(this);                               // MultiListener
        button2.addActionListener(new Eavesdropper(bottomTextArea));   // Eavesdropper
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        topTextArea.append(e.getActionCommand() + newline);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("MultiListener");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MultiListener contentPane = new MultiListener();
        contentPane.setOpaque(true);
        frame.setContentPane(contentPane);

        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}

class Eavesdropper implements ActionListener {
    JTextArea myTextArea;

    public Eavesdropper(JTextArea ta) {
        myTextArea = ta;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        myTextArea.append(e.getActionCommand() + "\n");
    }
}
